package acuario
import kotlin.math.PI

open class Acuario(open var largo: Int = 100, open var ancho: Int = 20, open var alto: Int = 40) {

    // volumen en litros calculado dinámicamente
    open var volumen: Int
        get() = (ancho * alto * largo) / 1000
        set(valor) {
            alto = (valor * 1000) / (ancho * largo)
        }

    open val forma = "rectángulo"

    // 90% del volumen
    open var agua: Double = 0.0
        get() = volumen * 0.9

    init {
        println("inicializando acuario")
    }

    fun imprimirTamano() {
        println(forma)
        println("Ancho: $ancho cm  Largo: $largo cm  Alto: $alto cm")
        println("Volumen: $volumen l")
        val pct = if (volumen != 0) (agua / volumen * 100.0) else 0.0
        println("Agua: ${String.format("%.2f", agua)} l  (${String.format("%.2f", pct)}% lleno)")
        println("-----")
    }

    // constructor secundario: calcula alto según número de peces
    constructor(numeroDePeces: Int) : this() {
        val tanque = numeroDePeces * 2000 * 1.1 // cm^3
        alto = (tanque / (largo * ancho)).toInt()
    }
}

class TanqueTorre(override var alto: Int = 40, var diametro: Int = 25) :
    Acuario(alto = alto, ancho = diametro, largo = diametro) {

    override var volumen: Int
        get() = ((PI * (ancho / 2.0) * (largo / 2.0) * alto) / 1000.0).toInt()
        set(valor) {
            alto = ((valor * 1000.0) / (PI * (ancho / 2.0) * (largo / 2.0))).toInt()
        }

    override var agua: Double
        get() = volumen * 0.8
        set(_) {} // no-op (si quieres, puedes recalcular alto aquí)

    override val forma = "cilindro"
}


