object CodigoEstados {

    public var EstadoActual: Estados = Estados.Idle()

    fun hacerCafe() {
        println("Estado Actual: $EstadoActual")
        var cafe: Int = 0
        when (EstadoActual) {
            is Estados.Idle -> {
                println("Idle")
                var salirIdle:String="d"

                if (readLine() != null) {
                        EstadoActual= Estados.EligiendoCafe
                }

            }
            is Estados.EligiendoCafe -> {
                cafe = elegirCafe();

            }

            is Estados.HaciendoCafe -> {

                interfazCafe(cafe)

            }

            is Estados.SirivendoCafe -> {
                println("Sirviendo café, espere")

            }

            is Estados.Error -> {
                println("La máquina tiene un error: ${(EstadoActual as Estados.Error).error}")
            }

        }


    }

    fun elegirCafe(): Int {
        var tipo: String = ""
        println("Elige tu cafe")
        println("1-Normal")
        println("2-Largo")
        println("3-Normal Doble")
        println("4-Largo Doble")

        var tipoConversion: Int = readLine()?.toIntOrNull() ?: 0
        return tipoConversion
    }

    fun interfazCafe(cafe: Int) {

        when (cafe) {
            1 -> {
                println("Preparando un  café normal , espere")

            }

            2 -> {
                println("Preparando un  café largo , espere")

            }

            3 -> {
                println("Preparando un  café doble , espere")

            }

            4 -> {
                println("Preparando un  café doble largo , espere")

            }


        }
    }
}