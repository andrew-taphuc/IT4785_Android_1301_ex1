package com.example.it4785_android_1301_ex1

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.it4785_android_1301_ex1.adapter.StudentAdapter
import com.example.it4785_android_1301_ex1.api.RetrofitClient
import com.example.it4785_android_1301_ex1.model.Student
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var searchEditText: TextInputEditText
    private lateinit var progressBar: ProgressBar
    private lateinit var emptyTextView: TextView
    private lateinit var adapter: StudentAdapter
    private var allStudents: List<Student> = emptyList()
    private var filteredStudents: List<Student> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        loadStudents()
        setupSearch()
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerView)
        searchEditText = findViewById(R.id.searchEditText)
        progressBar = findViewById(R.id.progressBar)
        emptyTextView = findViewById(R.id.emptyTextView)
    }

    private fun setupRecyclerView() {
        adapter = StudentAdapter(emptyList()) { student ->
            // Navigate to detail activity
            val intent = Intent(this, StudentDetailActivity::class.java)
            intent.putExtra("student", student)
            startActivity(intent)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun loadStudents() {
        progressBar.visibility = View.VISIBLE
        emptyTextView.visibility = View.GONE

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val students = RetrofitClient.apiService.getStudents()
                withContext(Dispatchers.Main) {
                    allStudents = students
                    filteredStudents = students
                    updateRecyclerView()
                    progressBar.visibility = View.GONE
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    emptyTextView.text = "Lỗi khi tải dữ liệu: ${e.message}"
                    emptyTextView.visibility = View.VISIBLE
                }
            }
        }
    }

    private fun setupSearch() {
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterStudents(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun filterStudents(query: String) {
        if (query.isBlank()) {
            filteredStudents = allStudents
        } else {
            filteredStudents = allStudents.filter { student ->
                student.hoten.contains(query, ignoreCase = true) ||
                        student.mssv.contains(query, ignoreCase = true)
            }
        }
        updateRecyclerView()
    }

    private fun updateRecyclerView() {
        adapter = StudentAdapter(filteredStudents) { student ->
            val intent = Intent(this, StudentDetailActivity::class.java)
            intent.putExtra("student", student)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        if (filteredStudents.isEmpty()) {
            emptyTextView.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            emptyTextView.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
    }
}
