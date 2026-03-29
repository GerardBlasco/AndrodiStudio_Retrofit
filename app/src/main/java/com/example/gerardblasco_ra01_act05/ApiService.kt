package com.example.gerardblasco_ra01_act05

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

public interface ApiService {
    @GET("/posts")
    fun getPosts(): Call<List<Post>>

    @GET("posts/{id}")
    fun getPost(@Path("id") id: Int): Call<Post>

    @GET("posts/{id}/comments")
    fun getComments(@Path("id") id: Int): Call<List<Comment>>
}