package com.example.artapp.data.repoImpl

import android.net.Uri
import android.util.Log
import com.example.artapp.data.appState.NetWorkState
import com.example.artapp.data.modles.User
import com.example.artapp.data.remote.ApiService
import com.example.artapp.data.utils.API_KEY
import com.example.artapp.data.utils.LOGIN_SUCCESSFUL
import com.example.artapp.data.utils.SOCIAL_USERS
import com.example.artapp.data.utils.USER_CREATED
import com.example.artapp.domina.repo.Repo

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.firestore.FirebaseFirestore
import jakarta.inject.Inject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import java.io.FileOutputStream
import android.content.Context
import com.example.artapp.data.modles.PostArtWork
import com.example.artapp.data.utils.POST_ADDED
import com.example.artapp.data.utils.USER_POST_COLLECTION
import kotlinx.coroutines.tasks.await
import java.util.UUID

class RepoImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    val firestore: FirebaseFirestore,
    val firebaseDatabase: FirebaseDatabase,
    val apiService: ApiService,
    val context: Context
) : Repo {

    override suspend fun createUser(user: User): Flow<NetWorkState<String>> {

        return callbackFlow {
            trySend(NetWorkState.Loading)
            firebaseAuth.createUserWithEmailAndPassword(user.email!!, user.password!!)
                .addOnCompleteListener {
                    if (it.isSuccessful) {
                        val uId = it.result.user!!.uid
                        firebaseDatabase.getReference().child(SOCIAL_USERS).child(uId).setValue(
                            User(
                                profileImage = user.profileImage,
                                id = uId,
                                name = user.name,
                                email = user.email,
                                password = user.password
                            )
                        ).addOnCompleteListener {
                            if (it.isSuccessful) {
                                trySend(NetWorkState.Success(USER_CREATED))
                            } else {
                                trySend(NetWorkState.Error("Error Occur in Realtime Database"))
                            }
                        }
                    } else {
                        trySend(NetWorkState.Error("Error Occur in authentication"))
                    }
                }
            awaitClose()
        }
    }

    override suspend fun loginUser(user: User): Flow<NetWorkState<String>> {
        return callbackFlow {
            trySend(NetWorkState.Loading)
            firebaseAuth.signInWithEmailAndPassword(user.email!!, user.password!!)
                .addOnSuccessListener {
                    trySend(NetWorkState.Success(LOGIN_SUCCESSFUL))
                }.addOnFailureListener {
                    trySend(NetWorkState.Error("Error Occur in authentication"))
                }
            awaitClose()
        }

    }

    override suspend fun profileDetails(): Flow<NetWorkState<User>> = callbackFlow {
        trySend(NetWorkState.Loading)

        val id = firebaseAuth.currentUser?.uid ?: run {
            trySend(NetWorkState.Error("User not logged in"))
            close()
            return@callbackFlow
        }

        Log.d("debug", "profileDetails: from rpoe id = ------------- $id")
        val ref = firebaseDatabase.reference.child(SOCIAL_USERS).child(id)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val user = snapshot.getValue(User::class.java)
                if (user != null) {
                    Log.d("debug", "profileDetails: from rpoe user = ------------- $user")
                    trySend(NetWorkState.Success(user))
                } else {
                    trySend(NetWorkState.Error("User not found"))
                }
            }

            override fun onCancelled(error: DatabaseError) {
                trySend(NetWorkState.Error(error.message))
            }
        }

        ref.addValueEventListener(listener)

        awaitClose { ref.removeEventListener(listener) }
    }

    override suspend fun uploadProfileImage(uri: Uri): Flow<NetWorkState<String>> = flow {
        emit(NetWorkState.Loading)

        try {
            // Convert Uri -> File safely
            val file = from(context, uri) // custom helper (see below)

            val requestBody = file.asRequestBody("image/*".toMediaTypeOrNull())
            val part = MultipartBody.Part.createFormData("image", file.name, requestBody)

            val response = apiService.uploadImage(part, API_KEY)

            if (response.isSuccessful && response.body() != null) {
                val url = response.body()!!.data?.url
                Log.d("upload", "Success: $url")
                emit(NetWorkState.Success(url.toString()))
            } else {
                Log.e("upload", "Failed: ${response.code()} - ${response.errorBody()?.string()}")
                emit(NetWorkState.Error("Upload failed: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(NetWorkState.Error("Exception: ${e.localizedMessage}"))
        }
    }

    override suspend fun uploadPost(postArtWork: PostArtWork): Flow<NetWorkState<String>> {
        return callbackFlow {
            trySend(NetWorkState.Loading)

            val id = UUID.randomUUID().toString()
            val postArtWorkWithId = postArtWork.copy(id = id) // copy ensures immutability

            val reference = firestore.collection(USER_POST_COLLECTION).document(id)

            reference.set(postArtWorkWithId)
                .addOnCompleteListener {
                    if (it.isSuccessful) {
                        trySend(NetWorkState.Success(POST_ADDED))
                    } else {
                        trySend(NetWorkState.Error(it.exception?.localizedMessage))
                    }
                }

            awaitClose()
        }
    }

    override suspend fun listAllPostArtWork(): Flow<NetWorkState<List<PostArtWork>>> = flow {

        emit(NetWorkState.Loading)
        try {
            val snapshot = firestore.collection(USER_POST_COLLECTION).get().await()
            val posts = snapshot.toObjects(PostArtWork::class.java)
            emit(NetWorkState.Success(posts))
        } catch (e: Exception) {
            emit(NetWorkState.Error(e.localizedMessage ?: "Unknown error"))
        }
    }

    override suspend fun allArtistList(): Flow<NetWorkState<List<User>>> = callbackFlow {
        trySend(NetWorkState.Loading)

        val ref = FirebaseDatabase.getInstance().getReference(SOCIAL_USERS)

        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val userList = mutableListOf<User>()
                for (child in snapshot.children) {
                    val user = child.getValue(User::class.java)
                    user?.let { userList.add(it) }
                }

                trySend(NetWorkState.Success(userList))
            }

            override fun onCancelled(error: DatabaseError) {
                trySend(NetWorkState.Error(error.message))
            }
        }

        ref.addValueEventListener(listener)

        awaitClose { ref.removeEventListener(listener) }
    }

    
    companion object FileUtil {
        fun from(context: Context, uri: Uri): File {
            val inputStream = context.contentResolver.openInputStream(uri)!!
            val file = File(context.cacheDir, "${System.currentTimeMillis()}.jpg")
            val outputStream = FileOutputStream(file)
            inputStream.copyTo(outputStream)
            outputStream.close()
            inputStream.close()
            return file
        }
    }

}

