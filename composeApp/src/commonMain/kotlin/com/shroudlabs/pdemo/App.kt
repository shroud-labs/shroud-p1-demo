package com.shroudlabs.pdemo

import androidx.compose.runtime.Composable
import com.shroudlabs.pdemo.designsystem.HelloTheme
import com.shroudlabs.pdemo.home.HomeRoute

@Composable
fun App() {
    HelloTheme {
        HomeRoute()
    }
}
