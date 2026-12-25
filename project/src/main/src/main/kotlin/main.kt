fun main() {
    val direction: Direction = Direction.EAST

//    println(direction.name)
//    println(direction.ordinal)
//
//    val parsedDirection = Direction.valueOf("kotlin")
//    println(direction.name)

    val apiValue = Direction.entries[2]
    println(apiValue)

    val color = HighlightColor.BLUE

    println(color.value)
}