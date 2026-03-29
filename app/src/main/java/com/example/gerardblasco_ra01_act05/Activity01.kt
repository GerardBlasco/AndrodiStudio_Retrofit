package com.example.gerardblasco_ra01_act05

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Response

class Activity01 : AppCompatActivity() {
    private lateinit var recycler: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_01)

        recycler = findViewById(R.id.recyclerPosts)
        recycler.layoutManager = LinearLayoutManager(this)

        fetchPosts()

        val goBackButton = findViewById<Button>(R.id.back_btn_act01)

        goBackButton.setOnClickListener{
            val changeActivityIntent = Intent(this, MainActivity::class.java)
            startActivity(changeActivityIntent)
        }
    }

    private fun fetchPosts(){
        val call = RetrofitInstance.api.getPosts()
        call.enqueue(object : retrofit2.Callback<List<Post>>{
            override fun onResponse(call: Call<List<Post>>, response: Response<List<Post>>){
                if(response.isSuccessful){
                    val posts = response.body()

                    if(posts != null){
                        recycler.adapter = PostAdapter(posts)
                    }

                    posts?.forEach{
                        Log.d("MainActivity", "Post Info: ${it.title}")
                    }
                } else {
                    Log.e("MainActivity", "Response Failed: ${response.code()}")
                }
            }

            override  fun onFailure(call: Call<List<Post>>, t: Throwable){
                Log.e("MainActivity", "API Call Failed: ${t.message}")
            }
        })
    }
}