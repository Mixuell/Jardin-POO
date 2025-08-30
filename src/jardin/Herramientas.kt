package jardin

// Interfaz
interface Herramienta {
    fun usar()
}

// Implementaciones
class Regadera : Herramienta {
    override fun usar() {
        println("Regando las plantas")
    }
}

class Pala : Herramienta {
    override fun usar() {
        println("Cavando la tierra")
    }
}
