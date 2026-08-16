package classes

class Person(
    val name: String = "",
    val age: Int = 0
) {
    var email: String = ""
    var nameLength: Int = 0

    init {
        println("Inside Init Block")
        nameLength = name.length
    }

    constructor(
        email: String,
        name: String = "",
        age: Int = 0
    ) : this(name, age) {
        this.email = email
    }

    fun action() {
        println("Person Walks")
    }
}

fun main() {
    val person = Person("Alex", 25)
    person.action()
    println("Name : ${person.name} and the age is ${person.age}")

    val person1 = Person()
    println("Name : ${person1.name} and the age is ${person1.age}")

    val person2 = Person(email = "abc@mail.com","Alex", 25)
    println("Name : ${person2.name} and the age is ${person2.age} and the email is ${person2.email}" +
            "and the nameLength is ${person2.nameLength}")
}
