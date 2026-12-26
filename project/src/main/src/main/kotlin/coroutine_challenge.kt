import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

private suspend fun loadItemsFromDB(): List<String> {
    delay(5000)
    return listOf("Kotlin", "Java", "Compose")
}

private suspend fun loadItemsFromNetwork(): List<String> {
    delay(5000)
    return listOf("Android","iOS","React")
}

fun main(): Unit = runBlocking {
    println("Starting...")
    val itemsDB = async {
        println("DB started")
        loadItemsFromDB()
    }
    val itemsNetwork = async {
        println("Network started")
        loadItemsFromNetwork()
    }

    println("Waiting for results...")

    val result = awaitAll(itemsDB, itemsNetwork)

    println("Results received: ${result.flatten()}")

    for (item in result.flatten()) {
        println(item)
    }

}