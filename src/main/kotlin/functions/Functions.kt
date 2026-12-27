package functions

fun main() {
    val unit = printName("Dilip")
    println("Unit is : $unit")

    val result = addition(1, 2)
    println("Result is : $result")

    val result1 = additionApproach1(1, 3)
    println("Result1 is : $result1")

}

fun printName(name : String) {
    println("Name is : $name")
}

fun addition(x : Int, y : Int) : Int {
    return x+y
}

fun additionApproach1(x : Int, y : Int) = x + y