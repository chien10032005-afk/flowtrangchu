package com.example.smarttasks.ui.viewmodel

import com.example.smarttasks.data.Task

// Sealed class cho trạng thái UI
sealed interface TaskUiState {
    data object Loading : TaskUiState
    data object Empty : TaskUiState // Tương ứng với "EmptyView"
    data class Success(val tasks: List<Task>) : TaskUiState
    data class Error(val message: String) : TaskUiState
}

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val task: Task) : DetailUiState
    data class Error(val message: String) : DetailUiState
}