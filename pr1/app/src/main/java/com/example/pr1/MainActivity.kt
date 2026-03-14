package com.example.pr1

import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis
import kotlin.random.Random
import java.io.IOException
import java.io.PrintStream
import java.nio.charset.StandardCharsets

// Имитация загрузки списка пользователей
suspend fun fetchUsers(): List<String> {
    println("Начинаю загрузку пользователей")
    delay(1800) // Имитация

    // Случайный сбой (33% вероятности)
    if (Random.nextInt(0, 3) == 0) {
        println("Ошибка при загрузке пользователей")
        throw IOException("Ошибка соединения при загрузке пользователей")
    }

    println("Пользователи загружены")
    return listOf("Alice", "Bob", "Charlie", "Diana", "Eve")
}

// Имитация загрузки статистики продаж
suspend fun fetchSales(): Map<String, Int> {
    println("Начинаю загрузку статистики продаж")
    delay(1200)

    if (Random.nextInt(0, 3) == 0) {
        println("Ошибка при загрузке продаж")
        throw IOException("Ошибка сервера при загрузке продаж")
    }

    println("Статистика продаж загружена")
    return mapOf(
        "Coffee" to 42,
        "Tea" to 19,
        "Croissant" to 15,
        "Sandwich" to 28
    )
}

// Имитация загрузки погоды
suspend fun fetchWeather(): List<String> {
    println("Начинаю загрузку погоды...")
    delay(2500)

    if (Random.nextInt(0, 3) == 0) {
        println("Ошибка при загрузке погоды!")
        throw IOException("Погодный сервер недоступен")
    }

    println("Погода загружена")
    return listOf(
        "Москва: -3°C, снег",
        "Нью-Йорк: +5°C, облачно",
        "Токио: +11°C, дождь",
        "Лондон: +2°C, туман"
    )
}

fun main() {
    System.setOut(PrintStream(System.out, true, StandardCharsets.UTF_8.name()))
    println("Запуск параллельной загрузки данных\n")

    val executionTime = measureTimeMillis {
        runBlocking {
            // три задачи параллельно
            val usersDeferred = async { fetchUsers() }
            val salesDeferred = async { fetchSales() }
            val weatherDeferred = async { fetchWeather() }

            println("Ожидание завершения всех задач\n")

            // Обрабатываем
            val users = try {
                usersDeferred.await()
            } catch (e: Exception) {
                println("Не удалось загрузить пользователей: ${e.message}")
                null
            }

            val sales = try {
                salesDeferred.await()
            } catch (e: Exception) {
                println("Не удалось загрузить продажи: ${e.message}")
                null
            }

            val weather = try {
                weatherDeferred.await()
            } catch (e: Exception) {
                println("Не удалось загрузить погоду: ${e.message}")
                null
            }

            // финальные результаты
            println("\n" + "=".repeat(50))
            println("ИТОГОВЫЕ РЕЗУЛЬТАТЫ")
            println("=".repeat(50))

            println("\nПОЛЬЗОВАТЕЛИ:")
            if (users != null) {
                users.forEachIndexed { index, name -> println("   ${index + 1}. $name") }
            } else {
                println("   Данные недоступны из-за ошибки")
            }

            println("\nПРОДАЖИ ЗА ДЕНЬ:")
            if (sales != null) {
                sales.forEach { (product, quantity) ->
                    println("   • $product: $quantity шт.")
                }
            } else {
                println("   Данные недоступны из-за ошибки")
            }

            println("\nПОГОДА:")
            if (weather != null) {
                weather.forEach { cityWeather -> println("   • $cityWeather") }
            } else {
                println("   Данные недоступны из-за ошибки")
            }
        }
    }

    println("\n" + "=".repeat(50))
    println("Общее время выполнения: ${executionTime / 1000.0} секунд")
    println("=".repeat(50))
}