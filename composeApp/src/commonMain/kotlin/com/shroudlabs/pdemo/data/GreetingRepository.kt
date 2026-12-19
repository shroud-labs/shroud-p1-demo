package com.shroudlabs.pdemo.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class GreetingRepository {
    val greeting: Flow<String> = flowOf("Hello, World!")
}
