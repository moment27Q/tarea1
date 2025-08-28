package zoologico

fun construirTanques() {
    println("\n=== Creando tanques ===")
    val tanque1 = Acuario()
    tanque1.imprimirTamano()

    val tanque2 = Acuario(numeroDePeces = 20)
    tanque2.imprimirTamano()

    val torre = TanqueTorre(diametro = 25, alto = 40)
    torre.imprimirTamano()
}

fun crearPeces() {
    println("\n=== Creando peces ===")
    val tiburon = Tiburon()
    val payaso = PezPayaso()

    println("El tiburón es de color ${tiburon.color}")
    tiburon.comer()

    println("El pez payaso es de color ${payaso.color}")
    payaso.comer()
}

fun main() {
    construirTanques()
    crearPeces()
}
