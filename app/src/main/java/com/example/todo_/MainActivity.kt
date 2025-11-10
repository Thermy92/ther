package com.example.todo_

import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var tasks: MutableList<String>
    private lateinit var editTextTask: EditText
    private lateinit var buttonAdd: Button
    private lateinit var textViewFooter: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        editTextTask = findViewById(R.id.editTextTask)
        buttonAdd = findViewById(R.id.buttonAdd)
        textViewFooter = findViewById(R.id.textViewFooter)

        // Charger les tâches sauvegardées
        tasks = loadTasks().toMutableList()
        updateTextView()

        // Ajouter une tâche
        buttonAdd.setOnClickListener {
            val newTask = editTextTask.text.toString().trim()
            if (newTask.isNotEmpty()) {
                tasks.add(newTask)
                saveTasks(tasks)
                updateTextView()
                editTextTask.text.clear()
                Toast.makeText(this, "Tâche ajoutée", Toast.LENGTH_SHORT).show()
                Log.d("TodoApp", "Ajouté: $newTask")
            }
        }
    }

    // Met à jour le TextView avec tâches cliquables
    private fun updateTextView() {
        val spannable = SpannableString(tasks.joinToString("\n\n"))
        var start = 0
        tasks.forEachIndexed { index, task ->
            val end = start + task.length
            val clickable = object : ClickableSpan() {
                override fun onClick(widget: View) {
                    val removed = tasks.removeAt(index)
                    saveTasks(tasks)
                    updateTextView()
                    Toast.makeText(widget.context, "Supprimé: $removed", Toast.LENGTH_SHORT).show()
                    Log.d("TodoApp", "Supprimé: $removed")
                }
            }
            spannable.setSpan(clickable, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            start = end + 2 // +2 pour "\n\n"
        }
        textViewFooter.text = spannable
        textViewFooter.movementMethod = LinkMovementMethod.getInstance()
    }

    // Sauvegarder la liste dans un fichier interne
    private fun saveTasks(list: List<String>) {
        openFileOutput("tasks.txt", MODE_PRIVATE).use { output ->
            output.write(list.joinToString("\n").toByteArray())
        }
    }

    // Charger les tâches depuis le fichier interne
    private fun loadTasks(): List<String> {
        return try {
            openFileInput("tasks.txt").bufferedReader().readLines()
        } catch (e: Exception) {
            emptyList()
        }
    }
}


