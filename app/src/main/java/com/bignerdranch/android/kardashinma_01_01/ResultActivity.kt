package com.bignerdranch.android.kardashinma_01_01

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val s1 = intent.getStringExtra("Spin1")
        val s2 = intent.getStringExtra("Spin2")
        val res = intent.getStringExtra("Result")

        val btn = findViewById<AppCompatButton>(R.id.btn_ent)

        val data1 = findViewById<TextView>(R.id.data1)
        val data2 = findViewById<TextView>(R.id.data2)
        val result = findViewById<TextView>(R.id.res)

        data1.text = s1
        data2.text = s2
        result.text = res

        btn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}