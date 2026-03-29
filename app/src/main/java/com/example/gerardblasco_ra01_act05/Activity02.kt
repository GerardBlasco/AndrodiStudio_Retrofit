package com.example.gerardblasco_ra01_act05

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Response

class Activity02 : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var postTitle: TextView
    private lateinit var postBody: TextView
    private lateinit var inputId: EditText
    private lateinit var searchButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_02)

        inputId = findViewById(R.id.inputPostId)
        searchButton = findViewById(R.id.btn_search)
        postTitle = findViewById(R.id.postTitle)
        postBody = findViewById(R.id.postBody)
        recycler = findViewById(R.id.recyclerComments)

        recycler.layoutManager = LinearLayoutManager(this)

        searchButton.setOnClickListener {
            val idText = inputId.text.toString()
            if (idText.isNotEmpty()) {
                val postId = idText.toInt()
                fetchPost(postId)
                fetchComments(postId)
            }
        }

        val goBackButton = findViewById<Button>(R.id.back_btn_act02)

        goBackButton.setOnClickListener{
            val changeActivityIntent = Intent(this, MainActivity::class.java)
            startActivity(changeActivityIntent)
        }
    }

    private fun fetchPost(id: Int) {
        RetrofitInstance.api.getPost(id).enqueue(object : retrofit2.Callback<Post> {
            override fun onResponse(call: Call<Post>, response: Response<Post>) {
                if (response.isSuccessful) {
                    val post = response.body()
                    postTitle.text = post?.title ?: "No encontrado"
                    postBody.text = post?.body ?: ""
                } else {
                    postTitle.text = "Error ${response.code()}"
                    postBody.text = ""
                }
            }

            override fun onFailure(call: Call<Post>, t: Throwable) {
                postTitle.text = "Error: ${t.message}"
                postBody.text = ""
            }
        })
    }

    private fun fetchComments(id: Int) {
        RetrofitInstance.api.getComments(id).enqueue(object : retrofit2.Callback<List<Comment>> {
            override fun onResponse(call: Call<List<Comment>>, response: Response<List<Comment>>) {
                if (response.isSuccessful) {
                    recycler.adapter = PostCommentAdapter(response.body() ?: emptyList())
                }
            }

            override fun onFailure(call: Call<List<Comment>>, t: Throwable) {
                recycler.adapter = PostCommentAdapter(emptyList())
            }
        })
    }
}