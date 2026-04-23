package com.example.sharedpreferences

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val city = findViewById<EditText>(R.id.edt_city)
        val email = findViewById<EditText>(R.id.edt_email)
        val saveBtn = findViewById<Button>(R.id.btn_save)

        // ✅ Single SharedPreferences instance
        val sharedPref = getSharedPreferences("UserData", Context.MODE_PRIVATE)

        // ⚠️ Optional: fallback from Intent (safe handling)
        val name = intent.getStringExtra("name") ?: ""
        val age = intent.getStringExtra("age") ?: ""

        // 🔄 Load saved values
        city.setText(sharedPref.getString("city", ""))
        email.setText(sharedPref.getString("email", ""))

        saveBtn.setOnClickListener {

            val editor = sharedPref.edit()

            // Save everything consistently
            editor.putString("name", name)
            editor.putString("age", age)
            editor.putString("city", city.text.toString())
            editor.putString("email", email.text.toString())

            editor.apply()

            Toast.makeText(this, "Data Saved Successfully!", Toast.LENGTH_SHORT).show()

            finish()
        }
    }
}