package com.example.gerardblasco_ra01_act05

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val goToActivity01 = findViewById<Button>(R.id.btn_act_01)

        goToActivity01.setOnClickListener{
            val changeActivityIntent = Intent(this, Activity01::class.java)
            startActivity(changeActivityIntent)
        }

        val goToActivity02 = findViewById<Button>(R.id.btn_act_02)

        goToActivity02.setOnClickListener{
            val changeActivityIntent = Intent(this, Activity02::class.java)
            startActivity(changeActivityIntent)
        }
    }
}