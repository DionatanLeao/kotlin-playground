package cast

import classes.Course

fun main() {
    val course = Course(
        1,
        "Reactive Programming in Modern Java using Project Reactor",
        "Dilip"
    )

    checkType(course)
    checkType("Dilip")

    val number = 1
    val numberDouble = number.toDouble()
    castNumber(numberDouble)
//    castNumber(number)

    println(numberDouble)
}

fun castNumber(any: Any) {
    when(any) {
        any as Double -> println("Value is Double")
    }
}

fun checkType(type: Any) {
    when(type) {
        is Course -> {
            println(type.copy())
        }
        is String -> {
            println(type.lowercase())
        }
    }
}
