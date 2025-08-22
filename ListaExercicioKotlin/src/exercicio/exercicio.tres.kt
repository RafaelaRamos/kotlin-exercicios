package exercicio

fun soma(i: Int, j: Int) = i + j
fun cat(i: String, j: String): String = "${i}${j}"

fun main() {
    println(foo(10, 20, ::soma))
    println(bar("Ped", "ro", ::cat))
}

fun foo(n1: Int, n2: Int, soma: (Int, Int) -> Int): Int {
    return soma(n1, n2);
}

fun bar(i: String, j: String, cat: (String, String) -> String): String {
    return cat(i, j)
}