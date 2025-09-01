package acuario

fun construirAcuario() {
    val miAcuario = Acuario()
    miAcuario.imprimirTamano()

    miAcuario.alto = 60
    miAcuario.imprimirTamano()

    val acuario2 = Acuario(ancho = 25)
    acuario2.imprimirTamano()

    val acuario3 = Acuario(alto = 35, largo = 110)
    acuario3.imprimirTamano()

    val acuario4 = Acuario(ancho = 25, alto = 35, largo = 110)
    acuario4.imprimirTamano()

    val acuario6 = Acuario(numeroDePeces = 29)
    acuario6.imprimirTamano()
    println("Volumen (cálculo directo): ${acuario6.ancho * acuario6.largo * acuario6.alto / 1000} l")
    println("-----")

    val acuario7 = Acuario(numeroDePeces = 29)
    acuario7.imprimirTamano()
    acuario7.volumen = 70
    acuario7.imprimirTamano()

    val miTorre = TanqueTorre(diametro = 25, alto = 45)
    miTorre.imprimirTamano()
}

fun crearPeces() {
    val tib = Tiburon()
    val pay = PezPayaso()
    println("Tiburón color: ${tib.color}")
    println("Pez Payaso color: ${pay.color}")
    tib.comer()
    pay.comer()
}

fun main() {
    construirAcuario()
    crearPeces()
}
