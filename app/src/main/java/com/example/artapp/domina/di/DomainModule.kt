package com.example.artapp.domina.di

import android.app.Application
import com.example.artapp.data.remote.ApiService
import com.example.artapp.data.repoImpl.RepoImpl
import com.example.artapp.domina.repo.Repo
import com.example.artapp.domina.useCases.AllArtistsUseCase
import com.example.artapp.domina.useCases.CreateUserUseCase
import com.example.artapp.domina.useCases.ListAllPostUseCase
import com.example.artapp.domina.useCases.LoginUserUseCase
import com.example.artapp.domina.useCases.PostUseCase
import com.example.artapp.domina.useCases.ProfileUseCase
import com.example.artapp.domina.useCases.UploadImageUseCase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object DomainModule {

    @Singleton
    @Provides
    fun provideFireBaseAuth(application: Application,firestore: FirebaseFirestore,firebaseDatabase: FirebaseDatabase,firebaseAuth: FirebaseAuth,apiService: ApiService): Repo {
        return RepoImpl(firebaseAuth,firestore,firebaseDatabase, context = application, apiService = apiService)
    }
    @Singleton
    @Provides
    fun provideSingUpUseCase(repo: Repo): CreateUserUseCase {
        return CreateUserUseCase(repo)
    }
    @Singleton
    @Provides
    fun provideLoginUseCase(repo: Repo): LoginUserUseCase {
        return  LoginUserUseCase(repo)
    }
    @Singleton
    @Provides
    fun provideProfileUseCase(repo: Repo): ProfileUseCase {
        return ProfileUseCase(repo)
    }
    @Singleton
    @Provides
    fun provideUploadImageUseCase(repo: Repo): UploadImageUseCase {
        return UploadImageUseCase(repo)
    }

    @Singleton
    @Provides
    fun provideUploadPostUseCase(repo: Repo): PostUseCase {
        return PostUseCase(repo)
    }

    @Singleton
    @Provides
    fun provideListAllPostUseCase(repo: Repo): ListAllPostUseCase {
        return ListAllPostUseCase(repo)
    }
    @Singleton
    @Provides
    fun provideListAllArtistUseCase(repo: Repo): AllArtistsUseCase {
        return AllArtistsUseCase(repo)
    }
}