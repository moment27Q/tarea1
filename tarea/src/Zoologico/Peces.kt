package zoologico

// Clase abstracta
abstract class Pez {
    abstract val color: String
}

// Interfaz
interface AccionPez {
    fun comer()
}

// Subclases de Pez
class Tiburon : Pez(), AccionPez {
    override val color = "gris"
    override fun comer() {
        println("El tiburón caza y come peces ")
    }
}

class PezPayaso : Pez(), AccionPez {
    override val color = "naranja con blanco"
    override fun comer() {
        println("El pez payaso come algas ")
    }
}
