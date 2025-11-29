package com.example.smarttasks.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.smarttasks.data.Task
import com.example.smarttasks.ui.viewmodel.DetailUiState
import com.example.smarttasks.ui.viewmodel.TaskViewModel

// Màn hình danh sách và EmptyView
@OptIn(ExperimentalMaterial3Api::class)

// Màn hình chi tiết
@Composable
fun TaskDetailScreen(
    taskId: Int,
    viewModel: TaskViewModel = viewModel(),
    navController: NavHostController
) {
    // Khởi động load detail khi màn hình được tạo
    LaunchedEffect(taskId) {
        viewModel.fetchTaskDetail(taskId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail") },
                actions = {
                    IconButton(onClick = {
                        // Nhấn xóa gọi API xóa và quay lại màn hình list
                        viewModel.deleteTask(taskId) {
                            navController.popBackStack()
                        }
                    }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete Task")
                    }
                }
            )
        }
    ) { padding ->
        when (val state = viewModel.detailUiState) {
            DetailUiState.Loading -> LoadingView()
            is DetailUiState.Success -> DetailContent(state.task, modifier = Modifier.padding(padding))
            is DetailUiState.Error -> ErrorView(state.message)
        }
    }
}

@Composable
fun DetailContent(task: Task, modifier: Modifier = Modifier) {
    // [Tương đương với giao diện Detail trong ảnh]
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        // Title
        Text(task.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))

        // Status & Category
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            DetailInfoChip("Category", task.category ?: "Work")
            DetailInfoChip("Status", task.status)
            DetailInfoChip("Priority", task.priority ?: "High")
        }

        Divider(Modifier.padding(vertical = 16.dp))

        // Subtasks (LazyColumn có thể thay bằng Column nếu danh sách nhỏ)
        Text("Subtasks", style = MaterialTheme.typography.titleMedium)
        task.subtasks?.forEach { subtask ->
            Row(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Checkbox(checked = subtask.completed, onCheckedChange = { /* Handle completion */ })
                Spacer(Modifier.width(8.dp))
                Text(subtask.text)
            }
        }

        Divider(Modifier.padding(vertical = 16.dp))

        // Attachments
        Text("Attachments", style = MaterialTheme.typography.titleMedium)
        task.attachments?.forEach { attachment ->
            Text("📄 ${attachment.fileName}", modifier = Modifier.padding(vertical = 4.dp))
        }
    }
}

@Composable
fun DetailInfoChip(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelSmall)
        Text(value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
    }
}