package com.example.schoolgardenapp

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.schoolgardenapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalculate.setOnClickListener {
            calculateArea()
        }

        binding.btnClear.setOnClickListener {
            clearForm()
        }
    }

    private fun calculateArea() {
        val widthText = binding.etWidth.text.toString().trim()
        val lengthText = binding.etLength.text.toString().trim()

        if (widthText.isEmpty() || lengthText.isEmpty()) {
            showError("กรุณากรอกความกว้างและความยาวให้ครบถ้วน")
            return
        }

        val width = widthText.toIntOrNull()
        val length = lengthText.toIntOrNull()

        if (width == null || length == null || width !in 1..1000 || length !in 1..1000) {
            showError("กรุณากรอกจำนวนเต็มระหว่าง 1–1,000 ทั้งสองช่อง")
            return
        }

        val area = width.toLong() * length.toLong()
        binding.tvError.visibility = View.GONE
        binding.tvError.text = ""
        binding.tvResult.text = "พื้นที่ = $area ตารางเมตร"
    }

    private fun clearForm() {
        binding.etWidth.text?.clear()
        binding.etLength.text?.clear()
        binding.tvError.visibility = View.GONE
        binding.tvError.text = ""
        binding.tvResult.text = "พื้นที่ = - ตารางเมตร"
        binding.etWidth.requestFocus()
        Toast.makeText(this, "ล้างข้อมูลแล้ว", Toast.LENGTH_SHORT).show()
    }

    private fun showError(message: String) {
        binding.tvResult.text = "พื้นที่ = - ตารางเมตร"
        binding.tvError.text = message
        binding.tvError.visibility = View.VISIBLE
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
