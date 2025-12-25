package com.example.play

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.logging.*

val client = HttpClient(OkHttp){
  install(Logging){
    logger = Logger.DEFAULT
    level = LogLevel.HEADERS
  }
}