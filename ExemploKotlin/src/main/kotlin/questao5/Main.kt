package questao5


fun processaInteiro(i: Int, f: (Int) -> Int): Int {
    return f(i)
}

fun processaInteiros(i: Int, j: Int, f: (Int, Int) -> Int): Int {
    return f(i, j)
}

// Funções
fun soma(i: Int, j: Int): Int {
    return i + j
}

fun multiplica(i: Int, j: Int): Int {
    return i * j
}

fun raizQuadrada(numero: Int): Int {
    for (n in 1..numero) {
        if (n * n == numero)
            return n
    }
    return -1
}

fun main() {
// 1. Chamadas do primeiro passo
    println(processaInteiro(16, f = ::raizQuadrada))
    println(processaInteiros(i = 4, j = 2, f = ::multiplica))
    println(processaInteiros(i = 5, j = 5, ::soma))


    // 2. Chamadas do segundo passo

    println(processaInteiros(5, j = 5, f = { x, y -> x + y }))
    println(processaInteiros(4, j = 2, f = { x, y -> x * y }))
    println(processaInteiro(16, f = { x -> kotlin.math.sqrt(x.toDouble()).toInt() }))


}
