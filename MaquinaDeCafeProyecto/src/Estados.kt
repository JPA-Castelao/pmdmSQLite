sealed class Estados {

    class Idle : Estados() {
        init {
            println("Estado neutro")
        }
    }

    object HaciendoCafe : Estados()
    object EligiendoCafe : Estados() {
        init {
            println("Esperando instrucciones")
        }
    }

    data class SirivendoCafe(val tipo: String) : Estados()
    data class Error(val error: String) : Estados()


}