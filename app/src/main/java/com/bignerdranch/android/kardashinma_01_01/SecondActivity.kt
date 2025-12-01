package com.bignerdranch.android.kardashinma_01_01

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.AppCompatButton

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val spin1 = findViewById<Spinner>(R.id.spin1)
        val spin2 = findViewById<Spinner>(R.id.spin2)
        val num = findViewById<EditText>(R.id.num)
        val btn = findViewById<AppCompatButton>(R.id.butt)

        val n:Int = num.text.toString().toInt()

        ArrayAdapter.createFromResource(
            this,
            R.array.bite_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spin1.adapter = adapter
            spin2.adapter = adapter
        }

        btn.setOnClickListener {
            if (n <= 0){
                val alert = AlertDialog.Builder(this)
                    .setTitle("Ошибка")
                    .setMessage("Неверное значение")
                    .setPositiveButton("Ok", null)
                    .create()
                    .show()
            }

            if(spin1.selectedItem == 0){
                when(spin2.selectedItem) {
                    0 -> n * 1
                    1 -> n / 1024
                    2 -> n / (Math.pow(1024.0, 2.0))
                    3 -> n / (Math.pow(1024.0, 3.0))
                    4 -> n / (Math.pow(1024.0, 4.0))
                    5 -> n / (Math.pow(1024.0, 5.0))
                }
            }
            else if(spin1.selectedItem == 1){
                when(spin2.selectedItem) {
                    0 -> n * 1024
                    1 -> n * 1
                    2 -> n / 1024
                    3 -> n / (Math.pow(1024.0, 2.0))
                    4 -> n / (Math.pow(1024.0, 3.0))
                    5 -> n / (Math.pow(1024.0, 4.0))
                }
            }
            else if(spin1.selectedItem == 2){
                when(spin2.selectedItem) {
                    0 -> n * Math.pow(1024.0, 2.0)
                    1 -> n * 1024
                    2 -> n * 1
                    3 -> n / 1024
                    4 -> n / (Math.pow(1024.0, 2.0))
                    5 -> n / (Math.pow(1024.0, 3.0))
                }
            }
            else if(spin1.selectedItem == 3){
                when(spin2.selectedItem) {
                    0 -> n * Math.pow(1024.0, 3.0)
                    1 -> n * Math.pow(1024.0, 2.0)
                    2 -> n * 1024
                    3 -> n * 1
                    4 -> n / 1024
                    5 -> n / (Math.pow(1024.0, 2.0))
                }
            }
            else if(spin1.selectedItem == 4){
                when(spin2.selectedItem) {
                    0 -> n * Math.pow(1024.0, 4.0)
                    1 -> n * Math.pow(1024.0, 3.0)
                    2 -> n * Math.pow(1024.0, 2.0)
                    3 -> n * 1024
                    4 -> n * 1
                    5 -> n / 1024
                }
            }
            else if(spin1.selectedItem == 5){
                when(spin2.selectedItem) {
                    0 -> n * Math.pow(1024.0, 5.0)
                    1 -> n * Math.pow(1024.0, 4.0)
                    2 -> n * Math.pow(1024.0, 3.0)
                    3 -> n * Math.pow(1024.0, 2.0)
                    4 -> n * 1024
                    5 -> n * 1
                }
            }

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra(spin1.selectedItem.toString(), "Spin1")
            intent.putExtra(spin2.selectedItem.toString(), "Spin2")
            intent.putExtra(n.toString(), "Result")
            startActivity(intent)
        }
    }
}