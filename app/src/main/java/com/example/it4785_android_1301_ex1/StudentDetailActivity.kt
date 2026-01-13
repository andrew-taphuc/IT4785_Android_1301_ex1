package com.example.it4785_android_1301_ex1

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.it4785_android_1301_ex1.model.Student
import com.example.it4785_android_1301_ex1.utils.ImageUtils

class StudentDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_detail)
        
        val student = intent.getSerializableExtra("student") as? Student
        
        if (student != null) {
            val thumbnailImageView: ImageView = findViewById(R.id.detailThumbnailImageView)
            val hotenTextView: TextView = findViewById(R.id.detailHotenTextView)
            val mssvTextView: TextView = findViewById(R.id.detailMssvTextView)
            val ngaysinhTextView: TextView = findViewById(R.id.detailNgaysinhTextView)
            val emailTextView: TextView = findViewById(R.id.detailEmailTextView)
            
            // Load ảnh bằng Glide - ghép với base URL
            val imageUrl = ImageUtils.getFullImageUrl(student.thumbnail)
            Glide.with(this)
                .load(imageUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .into(thumbnailImageView)
            
            hotenTextView.text = student.hoten
            mssvTextView.text = student.mssv
            ngaysinhTextView.text = student.ngaysinh ?: "Chưa cập nhật"
            emailTextView.text = student.email ?: "Chưa cập nhật"
        }
    }
}

