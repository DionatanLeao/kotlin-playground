package classes

open class User(
    val name: String
) {
    open val isLoggedIn: Boolean = false

    open fun login() {
        println("Inside user Login")
    }

    private fun secret() {
        println("Inside user private secret")
    }

    protected open fun logout() {
        println("Inside user protect logout")
    }


}

class Student(name: String) : User(name) {
    override var isLoggedIn: Boolean = false

    companion object {
        const val noOffEnrolledCourses = 10
        fun country() = "USA"
    }

    override fun login() {
        println("Inside Student Login")
        super.login()
    }

    public override fun logout() {
        super.logout()
        println("Inside Student logout")
    }
}

class Instructor(name: String) : User(name)

fun main() {
    val student = Student("Alex")
    println("name is: ${student.name}")
    student.login()
    student.isLoggedIn = true
    println("Logger in values is: ${student.isLoggedIn}")

    val country = Student.country()
    println("Country is: $country")
    println("noOffEnrolledCourses is: ${Student.noOffEnrolledCourses}")

    val instructor = Instructor("Dilip")
    println("name is: ${instructor.name}")
    instructor.login()
}