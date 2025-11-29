package com.example.smarttasks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.smarttasks.ui.theme.SmarttasksTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.smarttasks.ui.screens.TaskListScreen
import com.example.smarttasks.ui.screens.TaskDetailScreen
import com.example.smarttasks.ui.theme.*


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Giả định AppTheme đã được tạo
            SmarttasksTheme {
                UTHSmartTasksApp()
            }
        }
    }
}

@Composable
fun UTHSmartTasksApp() {
    val navController = rememberNavController()

    // Khai báo NavHost để quản lý các màn hình (destinations)
    NavHost(navController = navController, startDestination = "list") {

        // 1. Màn hình List (Trang chủ)
        composable("list") {
            TaskListScreen(navController = navController)
        }

        // 2. Màn hình Detail
        // Định nghĩa route có tham số (task ID)
        composable(
            route = "detail/{taskId}",
            arguments = listOf(navArgument("taskId") { type = NavType.IntType })
        ) { backStackEntry ->
            // Lấy taskId từ arguments
            val taskId = backStackEntry.arguments?.getInt("taskId")

            // Xử lý trường hợp không có ID (thực tế không xảy ra nếu đã check)
            if (taskId != null) {
                TaskDetailScreen(taskId = taskId, navController = navController)
            }
        }
    }
}