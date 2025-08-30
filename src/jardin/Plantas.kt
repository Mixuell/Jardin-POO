package jardin

// Clase abstracta
abstract class Planta {
    abstract val color: String
}

// Subclases
class Rosa : Planta() {
    override val color: String = "rojo"
}

class Girasol : Planta() {
    override val color: String = "amarillo"
}

