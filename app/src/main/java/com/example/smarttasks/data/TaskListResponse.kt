package com.example.smarttasks.data

import com.google.gson.annotations.SerializedName

//Tạo một Data Class Wrapper (Phù hợp với API)
data class TaskListResponse(
//    val tasks: List<Task>? = emptyList() Tên field 'tasks' phải khớp với key trong JSON
    val isSuccess: Boolean, // Thêm các trường khác (nếu cần)
    val message: String,

    // CHỖ SỬA QUAN TRỌNG NHẤT:
    // Ánh xạ key "data" trong JSON vào biến tasks trong Kotlin
    @SerializedName("data")
    val tasks: List<Task>? = emptyList()
)