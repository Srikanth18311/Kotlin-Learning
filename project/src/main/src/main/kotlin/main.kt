interface StringProvider {
    val placeHolder: String
    fun getString(id: Int): String = id.toString()
}

interface ResourceProvider: StringProvider {
    fun getDimension(id: Int): Long = id.toLong()
}

class DefaultResourceProvider: ResourceProvider {

    override val placeHolder: String = "<placeholder>"

    override fun getString(id: Int): String {
        return "id: $id"
    }

    override fun getDimension(id: Int): Long {
        return id.toLong()
    }

}

fun main() {
    val person: Person = Student(26, "Srikanth", "Vaddeboina")
    person.age
    person.printName()

    val someVariable: Any? = null
    if (someVariable is StringProvider) {
        println("The variable is a StringProvider")
    }

    var stringProvider: StringProvider = DefaultResourceProvider()
    println(stringProvider.getString(5))
    println(stringProvider.placeHolder)

}