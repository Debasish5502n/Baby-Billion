package com.example.babybillion.graph

object Graph {
    const val RootGraph = "rootGraph"
    const val MainScreenGraph = "mainScreenGraph"
    const val TaskGraph = "taskGraph"
}

sealed class TaskRouteScreen (var route: String) {

    object AddTask: TaskRouteScreen("addTask")
    object UpdateTask: TaskRouteScreen("updateTask")

}