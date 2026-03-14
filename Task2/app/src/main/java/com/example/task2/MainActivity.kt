package com.example.task2

import kotlinx.coroutines.*
import java.io.File
import java.security.MessageDigest
import java.io.IOException

// Suspend-функция для вычисления SHA-256 хэша файла
suspend fun File.calculateSha256(): String = withContext(Dispatchers.IO) {
    try {
        val digest = MessageDigest.getInstance("SHA-256")
        inputStream().use { inputStream ->
            val buffer = ByteArray(8192)
            var bytesRead: Int
            while (inputStream.read(buffer).also { bytesRead = it } != -1) {
                digest.update(buffer, 0, bytesRead)
            }
        }
        digest.digest().joinToString("") { "%02x".format(it) }
    } catch (e: Exception) {
        // Сохраняем имя файла до входа в корутину
        val fileName = this@calculateSha256.name
        throw IOException("Ошибка при чтении файла $fileName: ${e.message}")
    }
}

// Функция для рекурсивного поиска JSON файлов
fun findJsonFiles(directoryPath: String): List<File> {
    val directory = File(directoryPath)
    if (!directory.exists() || !directory.isDirectory) {
        println("Директория не найдена: $directoryPath")
        return emptyList()
    }

    return directory.walk()
        .filter { it.isFile && it.extension.equals("json", ignoreCase = true) }
        .toList()
}

// Функция для создания тестовых JSON файлов
fun createTestJsonFiles() {
    val testDir = File("./test_json_files")
    if (!testDir.exists()) testDir.mkdirs()

    val content1 = """{"name": "Alice", "age": 30}"""
    val content2 = """{"name": "Bob", "age": 25}"""

    File(testDir, "user1.json").writeText(content1)
    File(testDir, "user2.json").writeText(content2)
    File(testDir, "user1_copy.json").writeText(content1)
    File(testDir, "user3.json").writeText(content2)

    val subDir = File(testDir, "subfolder")
    subDir.mkdirs()
    File(subDir, "user1_copy2.json").writeText(content1)

    println("Созданы тестовые JSON файлы в папке: ${testDir.absolutePath}")
}

fun main() {
    System.setOut(java.io.PrintStream(System.out, true, "UTF-8"))
    println("ПОИСК ДУБЛИКАТОВ JSON ФАЙЛОВ")
    println("=".repeat(50))

    createTestJsonFiles()

    val searchPath = "./test_json_files"

    println("\nПоиск в директории: $searchPath")

    val jsonFiles = findJsonFiles(searchPath)

    if (jsonFiles.isEmpty()) {
        println("\nJSON файлы не найдены в указанной директории")
        return
    }

    println("\nНайдено JSON файлов: ${jsonFiles.size}")
    jsonFiles.forEachIndexed { index, file ->
        println("   ${index + 1}. ${file.name} (${file.length()} байт) - ${file.parent}")
    }

    println("\nНачинаю вычисление SHA-256 хэшей...")
    println("Таймаут установлен: 5 секунд\n")

    runBlocking {
        val result = withTimeoutOrNull(5000L) {
            val hashDeferreds = jsonFiles.map { file ->
                async {
                    file to file.calculateSha256()
                }
            }

            val hashResults = hashDeferreds.awaitAll()

            hashResults.groupBy(
                keySelector = { it.second },
                valueTransform = { it.first }
            ).filter { it.value.size > 1 }
        }

        println("\n" + "=".repeat(50))

        if (result == null) {
            println("ПРЕРВАНО ПО ТАЙМАУТУ (5 секунд)")
            println("   Операция заняла слишком много времени и была отменена")
        } else {
            if (result.isEmpty()) {
                println("ДУБЛИКАТЫ НЕ НАЙДЕНЫ")
                println("   Все файлы уникальны.")
            } else {
                println("НАЙДЕНЫ ГРУППЫ ДУБЛИКАТОВ:")
                println("=".repeat(50))

                result.entries.forEachIndexed { groupIndex, entry ->
                    val hash = entry.key
                    val files = entry.value
                    println("\nГруппа ${groupIndex + 1} (хэш: ${hash.take(16)}...)")
                    files.forEachIndexed { fileIndex, file ->
                        println("   ${fileIndex + 1}. ${file.path}")
                    }
                }
            }
        }
    }

    println("\n" + "=".repeat(50))
    println("Поиск завершен")
}