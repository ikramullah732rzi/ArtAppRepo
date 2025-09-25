package com.example.artapp.data.modles

import com.google.gson.annotations.SerializedName

data class User(

    val profileImage: String?=null,
    val id: String?=null,
    val name: String?=null,
    val email: String?=null,
    val password: String?=null,
)


// post artwork data class
data class PostArtWork(
    val id : String?=null,
    var title : String?=null,
    var description : String?=null,
    var artImage : String?=null

    )

data class ImgBBResponse(
    val data: ImgData?,
    val success: Boolean,
    val status: Int
)

data class ImgData(
    val url: String?,
    @SerializedName("display_url") val displayUrl: String?,
    @SerializedName("delete_url") val deleteUrl: String?
)


