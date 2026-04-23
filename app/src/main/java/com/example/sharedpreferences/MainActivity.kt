package com.example.sharedpreferences

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val name = findViewById<EditText>(R.id.edt_name)
        val age = findViewById<EditText>(R.id.edt_age)
        val nextBtn = findViewById<Button>(R.id.btn_next)

        val checkBox = findViewById<CheckBox>(R.id.cb_terms)
        val notifySwitch = findViewById<Switch>(R.id.switch_notify)

        val sharedPref = getSharedPreferences("UserData", MODE_PRIVATE)

        // 🔄 LOAD DATA (ALWAYS ON START)
        val savedName = sharedPref.getString("name", "")
        val savedAge = sharedPref.getString("age", "")

        name.setText(savedName)
        age.setText(savedAge)

        checkBox.isChecked = sharedPref.getBoolean("terms", false)
        notifySwitch.isChecked = sharedPref.getBoolean("notify", false)

        // 🧪 DEBUG LOG (check if data exists)
        Log.d("SP_DEBUG", "Name=$savedName Age=$savedAge")

        nextBtn.setOnClickListener {

            if (!checkBox.isChecked) {
                Toast.makeText(
                    this,
                    "Please accept Terms & Conditions",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val editor = sharedPref.edit()

            val nameText = name.text.toString()
            val ageText = age.text.toString()

            // 🚨 Ensure values are not accidentally empty
            if (nameText.isEmpty() || ageText.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            editor.putString("name", nameText)
            editor.putString("age", ageText)
            editor.putBoolean("terms", checkBox.isChecked)
            editor.putBoolean("notify", notifySwitch.isChecked)

            editor.apply()

            Toast.makeText(this, "Saved Successfully", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, SecondActivity::class.java))
        }
    }
}