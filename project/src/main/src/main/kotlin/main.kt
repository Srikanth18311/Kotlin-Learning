import kotlin.random.Random

fun main() {
    when (val result = getString()) {
        is StringResult.Error -> println("There was an error")
        is StringResult.Success -> println(result.value)
    }
}

fun getString(): StringResult {
//    val result = getRandomString()
//    return if (result != "9") {
//        StringResult.Error.getErrorCode(5).toString()
//    } else {
//        StringResult.Success.getSuccessTitle(result)
//    }

    return try {
        StringResult.Success(getRandomString())
    } catch (error: IllegalStateException) {
        StringResult.Error(error)
    }
}

fun getRandomString(): String {
    val rand = Random.nextInt(10)
    return if (rand > 5) {
        throw IllegalStateException()
    } else {
        rand.toString()
    }
}