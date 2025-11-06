package com.example.secguard.util

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

/**
 * Centralized coroutine dispatchers for structured concurrency
 */
object CoroutineDispatchers {
    val Main: CoroutineDispatcher = Dispatchers.Main
    val IO: CoroutineDispatcher = Dispatchers.IO
    val Default: CoroutineDispatcher = Dispatchers.Default
    val Unconfined: CoroutineDispatcher = Dispatchers.Unconfined
}
