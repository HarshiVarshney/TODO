package com.example.todo

import android.os.Bundle
import android.graphics.Color
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    val tasks = mutableListOf<task>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val input = findViewById<EditText>(R.id.taskInput)
        val addButton = findViewById<Button>(R.id.addButton)
        val container = findViewById<LinearLayout>(R.id.taskContainer)
        val clearButton = findViewById<Button>(R.id.clearbtn)

        addButton.setOnClickListener {
            val taskText = input.text.toString().trim()
            if (taskText.isNotEmpty()){
                val taskobj = Task(taskText)
                if (!tasks.contains(taskobj)){
                    tasks.add(taskobj)
                    Log.d("MainActivity" , "Task added: ${tasks}")

                    val checkBox = CheckBox(this)
                    checkBox.text = taskobj.name
                    checkBox.textSize = 17f
                    checkBox.setTextColor(Color.BLACK)
                    checkBox.setPadding(12, 12, 12, 12)
                    checkBox.setBackgroundColor(Color.WHITE)

                    container.addView(checkBox)
                    input.text.clear()
                }
                else{
                    Toast.makeText(this, "Task already exists!", Toast.LENGTH_SHORT).show()
                }
            }
            else{
                Toast.makeText(this, "Enter a task!", Toast.LENGTH_SHORT).show()
            }
        }

        clearButton.setOnClickListener {
            tasks.clear()
            container.removeAllViews()
        }
    }
}




