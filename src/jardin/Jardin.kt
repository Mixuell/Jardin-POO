package jardin

import kotlin.math.PI

// Superclase Jardin
open class Jardin(
    open var largo: Int = 50,
    open var ancho: Int = 30
) {
    open var area: Int
        get() = largo * ancho
        set(valor) {
            ancho = if (largo != 0) valor / largo else 0
        }

    open val forma = "rectángulo"

    init {
        println("Inicializando jardín")
    }

    open fun imprimirTamano() {
        println("Forma: $forma")
        println("Largo: $largo m, Ancho: $ancho m")
        println("Área: $area m²")
    }
}

// Subclase JardinCircular
class JardinCircular(
    var radio: Int
) : Jardin(largo = radio * 2, ancho = radio * 2) {

    override var area: Int
        get() = (PI * radio * radio).toInt()
        set(valor) {
            radio = kotlin.math.sqrt(valor / PI).toInt()
        }

    override val forma = "círculo"

    override fun imprimirTamano() {
        println("Forma: $forma")
        println("Radio: $radio m")
        println("Área: $area m²")
    }
}

