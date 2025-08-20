package com.example.calculadora

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val etn_1 = findViewById<EditText>(R.id.etn_1)
        val etn_2 = findViewById<EditText>(R.id.etn_2)
        val btn_soma = findViewById<Button>(R.id.btn_soma)
        val btn_sub = findViewById<Button>(R.id.btn_sub)
        val btn_mult = findViewById<Button>(R.id.btn_mult)
        val btn_div = findViewById<Button>(R.id.btn_div)
        val tv_resultado = findViewById<TextView>(R.id.textView_result)

        btn_soma.setOnClickListener {
            val num1 = etn_1.text.toString().toDouble()
            val num2 = etn_2.text.toString().toDouble()
            val soma = num1 + num2
            tv_resultado.text = soma.toString()

        }

        btn_sub.setOnClickListener {
            val num1 = etn_1.text.toString().toDouble()
            val num2 = etn_2.text.toString().toDouble()
            val sub = num1 - num2
            tv_resultado.text = sub.toString()
        }

        btn_mult.setOnClickListener {
            val num1 = etn_1.text.toString().toDouble()
            val num2 = etn_2.text.toString().toDouble()
            val mult = num1 * num2
            tv_resultado.text = mult.toString()
        }

        btn_div.setOnClickListener {
            val num1 = etn_1.text.toString().toDouble()
            val num2 = etn_2.text.toString().toDouble()
            val div = num1 / num2
            tv_resultado.text = div.toString()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}