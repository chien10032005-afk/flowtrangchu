package com.example.smarttasks.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarttasks.data.UthTaskApiService
import com.example.smarttasks.data.RetrofitClient
import kotlinx.coroutines.launch
import com.example.smarttasks.data.TaskListResponse

// ViewModel cho List và Logic API
class TaskViewModel(
    private val apiService: UthTaskApiService = RetrofitClient.apiService
) : ViewModel() {

    // Trạng thái cho màn hình List
    var tasksUiState by mutableStateOf<TaskUiState>(TaskUiState.Loading)
        private set

    // Trạng thái cho màn hình Detail
    var detailUiState by mutableStateOf<DetailUiState>(DetailUiState.Loading)
        private set

    init {
        fetchTasks()
    }

    // Lấy danh sách công việc
//    fun fetchTasks() {
//        viewModelScope.launch {
//            tasksUiState = TaskUiState.Loading
//            tasksUiState = try {
//                val tasks = apiService.getAllTasks()
//                if (tasks.isEmpty()) {
//                    TaskUiState.Empty
//                } else {
//                    TaskUiState.Success(tasks)
//                }
//            } catch (e: Exception) {
//                TaskUiState.Error("Tải công việc thất bại: ${e.message}")
//            }
//        }
//    }
    fun fetchTasks() {
        viewModelScope.launch {
            tasksUiState = TaskUiState.Loading
            tasksUiState = try {
                // 1. Nhận về đối tượng Wrapper Response
                val tasksResponse = apiService.getAllTasks()

                // 2. Lấy danh sách Task thực tế từ Wrapper
                val tasks = tasksResponse.tasks?: emptyList()

                if (tasks.isEmpty()) {
                    TaskUiState.Empty
                } else {
                    TaskUiState.Success(tasks)
                }
            } catch (e: Exception) {
                // Giữ nguyên logic xử lý lỗi
                TaskUiState.Error("Tải công việc thất bại: ${e.message}")
            }
        }
    }

    // Lấy chi tiết công việc
    fun fetchTaskDetail(taskId: Int) {
        viewModelScope.launch {
            detailUiState = DetailUiState.Loading
            detailUiState = try {
                val task = apiService.getTaskDetail(taskId)
                DetailUiState.Success(task)
            } catch (e: Exception) {
                DetailUiState.Error("Tải chi tiết công việc thất bại: ${e.message}")
            }
        }
    }

    // Xóa công việc
    fun deleteTask(taskId: Int, onDeleteSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                val response = apiService.deleteTask(taskId)
                if (response.isSuccessful) {
                    // Cập nhật lại danh sách sau khi xóa
                    fetchTasks()
                    onDeleteSuccess()
                } else {
                    println("Lỗi DEL API: ${response.code()}")
                    // Có thể thêm logic thông báo lỗi (Toast/Snackbar) ở đây
                }
            } catch (e: Exception) {
                println("Lỗi xóa: ${e.message}")
            }
        }
    }
}