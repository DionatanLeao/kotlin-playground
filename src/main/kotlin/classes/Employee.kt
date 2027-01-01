package classes

data class Employee(
    val id: Int,
    val name: String
)

fun main() {
    val employee = Employee(1, "Dilip")
    println(employee)

    val employee1 = Employee(2, "Dilip")
    println("Employee check is: ${employee == employee1}")

    val employee3 = employee.copy(id = 3)
    println(employee3)

}