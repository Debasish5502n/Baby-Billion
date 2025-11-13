package com.example.babybillion.graph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.babybillion.features.task.ui.TaskView
import com.example.babybillion.graph.TaskGraph

@Composable
fun RootNavGraph() {
    val rootNavController: NavHostController = rememberNavController()
    NavHost(
        navController = rootNavController,
        route = Graph.RootGraph,
        startDestination = Graph.MainScreenGraph
    ) {
        composable(route = Graph.MainScreenGraph){
            TaskView(
                navController = rootNavController,
            )
        }
        TaskGraph(
            rootNavController = rootNavController
        )

    }
}