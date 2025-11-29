package com.example.smarttasks.data

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.DELETE
import retrofit2.http.Path

// Retrofit Interface

interface UthTaskApiService {
    companion object {
        const val BASE_URL = "https://amock.io/api/researchUTH/"
    }

    // GET | Lấy danh sách công việc
//    @GET("tasks")
//    suspend fun getAllTasks(): List<Task>

    // Thay đổi từ List<Task> sang TaskListResponse
    @GET("tasks")
    suspend fun getAllTasks(): TaskListResponse

    // GET | Lấy chi tiết công việc theo ID
    @GET("task/{taskId}")
    suspend fun getTaskDetail(@Path("taskId") taskId: Int): Task

    // DEL | Xóa công việc theo ID
    @DELETE("task/{taskId}")
    suspend fun deleteTask(@Path("taskId") taskId: Int): Response<Unit>
    // Response<Unit> để xử lý HTTP status code (200, 204) mà không cần body
}