package com.example.calculator   // make sure this matches your package name

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etValue1: EditText = findViewById(R.id.etValue1)
        val etValue2: EditText = findViewById(R.id.etValue2)
        val etResult: EditText = findViewById(R.id.etResult)

        val btnAdd: Button = findViewById(R.id.btnAdd)
        val btnSub: Button = findViewById(R.id.btnSub)
        val btnMul: Button = findViewById(R.id.btnMul)
        val btnDiv: Button = findViewById(R.id.btnDiv)
        val btnMod: Button = findViewById(R.id.btnMod)

        // Function to get numbers safely
        fun getNumbers(): Pair<Double, Double>? {
            if (etValue1.text.isEmpty() || etValue2.text.isEmpty()) {
                Toast.makeText(this, "Enter both values", Toast.LENGTH_SHORT).show()
                return null
            }
            return Pair(
                etValue1.text.toString().toDouble(),
                etValue2.text.toString().toDouble()
            )
        }

        // Addition
        btnAdd.setOnClickListener {
            getNumbers()?.let {
                etResult.setText((it.first + it.second).toString())
            }
        }

        // Subtraction
        btnSub.setOnClickListener {
            getNumbers()?.let {
                etResult.setText((it.first - it.second).toString())
            }
        }

        // Multiplication
        btnMul.setOnClickListener {
            getNumbers()?.let {
                etResult.setText((it.first * it.second).toString())
            }
        }

        // Division
        btnDiv.setOnClickListener {
            getNumbers()?.let {
                if (it.second == 0.0) {
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                } else {
                    etResult.setText((it.first / it.second).toString())
                }
            }
        }

        // Modulus
        btnMod.setOnClickListener {
            getNumbers()?.let {
                etResult.setText((it.first % it.second).toString())
            }
        }
    }
}
