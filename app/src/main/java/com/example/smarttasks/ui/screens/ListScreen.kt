package com.example.smarttasks.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.smarttasks.data.Task
import com.example.smarttasks.ui.viewmodel.TaskViewModel
import com.example.smarttasks.ui.viewmodel.TaskUiState

// Màn hình danh sách và EmptyView
@OptIn(ExperimentalMaterial3Api::class)

// Màn hình danh sách và EmptyView
@Composable
fun TaskListScreen(
    viewModel: TaskViewModel = viewModel(),
    navController: NavHostController
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("UTH SmartTasks") }) }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            when (val state = viewModel.tasksUiState) {
                TaskUiState.Loading -> LoadingView()
                TaskUiState.Empty -> EmptyView()
                is TaskUiState.Success -> TodoListContent(state.tasks, navController)
                is TaskUiState.Error -> ErrorView(state.message)
            }
        }
    }
}

// --- Composable con ---

@Composable
fun TodoListContent(tasks: List<Task>, navController: NavHostController) {
    // [Tương đương với giao diện Todo List trong ảnh]
    LazyColumn(contentPadding = PaddingValues(8.dp)) {
        items(tasks) { task ->
            TaskItem(task) {
                navController.navigate("detail/${task.id}") // Điều hướng chi tiết
            }
        }
    }
}

@Composable
fun TaskItem(task: Task, onClick: () -> Unit) {
    // Thiết kế giống card trong ảnh: Title, Status, Time
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Column(modifier = Modifier.weight(1f)) {
                Text(task.title, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                // Hiển thị Status & Priority (nếu có)
                Text("Status: ${task.status}", style = MaterialTheme.typography.bodySmall)
            }


            // Thời gian ở góc phải
//            Text(task.dueDate.split(" ").lastOrNull() ?: "", style = MaterialTheme.typography.bodySmall)

            // SỬA: Sử dụng ?. để gọi split() nếu task.dueDate không null.
            // Dùng ?: "..." để hiển thị một chuỗi rỗng nếu task.dueDate là null.
            val displayTime = task.dueDate
                ?.split(" ")    // Gọi split() an toàn chỉ khi task.dueDate KHÔNG NULL
                ?.lastOrNull() // Lấy phần tử cuối cùng (thời gian)
                ?: "N/A"       // Nếu toàn bộ quá trình thất bại (dueDate là null), hiển thị "N/A"

            Text(displayTime, style = MaterialTheme.typography.bodySmall)

        }
    }
}

@Composable
fun EmptyView() {
    // [Tương đương với giao diện List Empty trong ảnh]
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Icon (thay bằng icon Zzzz trong ảnh)
        Text("Zzz", style = MaterialTheme.typography.displayLarge)
        Spacer(Modifier.height(16.dp))
        Text("No Tasks Yet!", style = MaterialTheme.typography.headlineSmall)
        Text("Stay productive—add something to do", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun LoadingView() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorView(message: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Lỗi: $message")
    }
}