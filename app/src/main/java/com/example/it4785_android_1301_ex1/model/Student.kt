package com.example.it4785_android_1301_ex1.model

import java.io.Serializable

data class Student(
    val thumbnail: String,
    val hoten: String,
    val mssv: String,
    val ngaysinh: String?,
    val email: String?
) : Serializable

