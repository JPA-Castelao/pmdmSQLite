package example.myapp

open class Aquarium(open var width: Int = 100, open var length: Int = 100, open var height: Int = 40) {

    open var volume: Int
        get() = width * height * length / 1000
        set(value) {
            height = (value * 1000) / (width * length)
        }
    open val shape = "rectangle"
    open var water: Double = 0.0
        get() = volume * 0.9


    init {
        println("Variable has been ignited")
    }

    constructor(numberOfFish: Int) : this() {
        val tank = numberOfFish * 2000 * 1.1
        height = (tank / (length * width)).toInt()

    }

    fun printSize() {

        println("\n Shape: "+shape)
        println(
                    "Width: $width cm" +
                    "\n Lenght:$length cm " +
                    "\n Height: $height cm"
        )

        println("Volume: $volume l Water: $water l (${water / volume * 100.0}% full)")
    }


}

open class TowerTank(override var height: Int, var diameter: Int): Aquarium(height = height, width = diameter, length = diameter){

}