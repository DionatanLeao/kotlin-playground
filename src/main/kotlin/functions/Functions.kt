package functions

import java.time.LocalDate

fun main() {
    val unit = printName("Dilip")
    println("Unit is : $unit")

    val result = addition(1, 2)
    println("Result is : $result")

    val result1 = additionApproach1(1, 3)
    println("Result1 is : $result1")

    printPersonDetails("Dilip", "abc@email.com", LocalDate.parse("2000-01-01"))
    printPersonDetails("Dilip")
    printPersonDetails(name = "Dilip", dob = LocalDate.parse("2000-01-01"))
    printPersonDetails(dob = LocalDate.parse("2000-01-01"), name = "Dilip", email = "abc@email.com")

}

fun printName(name : String) {
    println("Name is : $name")
}

fun addition(x : Int, y : Int) : Int {
    return x+y
}

fun additionApproach1(x : Int, y : Int) = x + y

fun printPersonDetails(
    name: String,
    email: String = "",
    dob: LocalDate = LocalDate.now()
) {
    println("Name is $name and the email is $email and the dob is $dob")
}