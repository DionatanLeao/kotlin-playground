package interfaces

import classes.Course

interface CourseRepository {
    val isCoursePersisted: Boolean
    fun getById(id: Int): Course
    fun save(course: Course): Int {
        println("course: $course")
        return course.id
    }
}

interface Repository {
    fun getAll(): Any
}

class SqlCourseRepository : CourseRepository, Repository {
    override var isCoursePersisted: Boolean = false

    override fun getById(id: Int): Course {
        return Course(
            id,
            "Reactive Programming in Modern Java using Project Reactor",
            "Dilip"
        )
    }

    override fun save(course: Course): Int {
        isCoursePersisted = true
        return super.save(course)
    }

    override fun getAll(): Any {
        return 1
    }
}

class NoSqlCourseRepository : CourseRepository {
    override val isCoursePersisted: Boolean = false

    override fun getById(id: Int): Course {
        return Course(
            id,
            "Reactive Programming in Modern Java using Project Reactor",
            "Dilip"
        )
    }

    override fun save(course: Course): Int {
        println("course in NoSqlCourseRepository: $course")
        return super.save(course)
    }
}

interface A {
    fun doSomething() {
        println("doSomething in A")
    }
}

interface B {
    fun doSomething() {
        println("doSomething in B")
    }
}

class AB: A, B {
    override fun doSomething() {
        super<A>.doSomething()
        super<B>.doSomething()
        println("doSomething in AB")
    }
}

fun main() {
    val sqlCourseRepository = SqlCourseRepository()
    val course = sqlCourseRepository.getById(1)
    println("Course is $course")
    val courseId = sqlCourseRepository.save(course)
    println("Course persisted value is ${sqlCourseRepository.isCoursePersisted}")
    println("CourseId is $courseId")


    val noSqlCourseRepository = NoSqlCourseRepository()
    val course1 = noSqlCourseRepository.getById(2)
    println("Course is $course1")
    val courseId1 = noSqlCourseRepository.save(course1)
    println("CourseId is $courseId1")

    val ab = AB()
    ab.doSomething()
}