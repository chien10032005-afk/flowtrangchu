package com.example.smarttasks.data

import com.google.gson.annotations.SerializedName

data class Task (
    val id: Int,
    val title: String,
    val status: String, // Ví dụ: "In Progress", "Pending"
    @SerializedName("due_date")
    val dueDate: String? = null, // Format: 14:00 2500/03-26
    @SerializedName("createdAt")
    val createdAt: String? = null,

    // Các trường chi tiết thêm (cho màn Detail)
    val description: String? = null,
    val category: String? = null,
    val priority: String? = null, // Ví dụ: "High"
    val subtasks: List<Subtask>? = emptyList(),
    val attachments: List<Attachment>? = emptyList()

)

data class Subtask(
    val id: Int?,
    val text: String,
    val completed: Boolean = false // Giả định có trường này
)

data class Attachment(
    val fileName: String
)