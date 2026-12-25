
val Int.isEven: Boolean
    get() = this.mod(2) == 0

fun main() {
    //millisInHours(4)
    //millisInHours(10)

    println(4.millisInHours())

    "[abc]+".toRegex()

    println(7.isEven)
    println(8.isEven)

    "Generic function".log()
    5.log()
}