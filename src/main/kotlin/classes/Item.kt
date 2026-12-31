package classes

class Item() {
    var name: String = ""

    constructor(name: String) : this() {
        this.name = name
    }
}

fun main() {
    val item = Item("Iphone")
    println("Item name is ${item.name}")

    item.name = "Iphone 13"
    println("Item name is ${item.name}")
}