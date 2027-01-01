package classes

class Item() {
    var name: String = ""
    var price: Double = 0.0
        get() {
            println("Inside Getter")
            return field
        }
        set(value) {
        if (value >= 0.0) {
            field = value
        } else {
            throw IllegalArgumentException("Negative Price is not Allowed!")
        }
    }

    constructor(name: String) : this() {
        this.name = name
    }
}

fun main() {
    val item = Item("Iphone")
    println("Item name is ${item.name}")

    item.name = "Iphone 13"
    println("Item name is ${item.name}")
    item.price = 10.0
    println(item.price)
}