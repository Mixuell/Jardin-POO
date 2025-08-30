package jardin
fun construirJardin() {
    println("=== Jardines ===")
    val rectangular = Jardin(60, 40)
    rectangular.imprimirTamano()

    val circular = JardinCircular(15)
    circular.imprimirTamano()
}

fun crearPlantas() {
    println("\n=== Plantas ===")
    val rosa = Rosa()
    val girasol = Girasol()

    println("La rosa es de color: ${rosa.color}")
    println("El girasol es de color: ${girasol.color}")
}

fun usarHerramientas() {
    println("\n=== Herramientas ===")
    val regadera = Regadera()
    val pala = Pala()

    regadera.usar()
    pala.usar()
}

fun main() {
    construirJardin()
    crearPlantas()
    usarHerramientas()
}

