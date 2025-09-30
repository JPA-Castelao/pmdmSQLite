package example.myapp

fun buildAquarium() {
    val myAquarium = Aquarium();

    val acuario1 = Aquarium(25)

    val acuario2 = Aquarium(length = 20)

    val acuario3 = Aquarium(height = 50)

    val acuario4 = Aquarium(170)

    val acuario6 = Aquarium(length = 25, width = 25, height = 40)
    acuario4.volume = 70
    println(acuario4.volume)
    acuario1.printSize()
    acuario2.printSize()
    acuario3.printSize()
    acuario4.printSize()
    acuario6.printSize()


}

fun main() {
    buildAquarium()

}