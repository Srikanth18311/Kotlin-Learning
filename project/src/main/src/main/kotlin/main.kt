fun main() {
    val task1 = Task("1","Build search feature")
    val task2 = Task("1","Build search feature")

    println(task1.name)
    println(task2.name)

    val task2Copy = task2.copy(id = "2")

    val (id,name) = task1
    println(id)
    println(name)

    if (task2Copy == task2) {
        println("Tasks are same")
    } else {
        println("Tasks are different")
    }
}