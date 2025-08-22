package exercicio

/* exercicio 1 da lista de introdução ao Kotlin */
fun main() {
    val listaCursos: MutableList<String> = mutableListOf(
        "Sistemas para Dispositivos Móveis",
        "Análise e Desevolvimento de Sistemas"
    )
    listaCursos.add("Técnico em Informática para Internet")
    listaCursos.add("Manutenção de Aeronaves")
    listaCursos.add("Técnico em Células")
    listaCursos.add("Processos Gerenciais")

    val listaCursoSistemas = recuperarListaCursoSistemas(listaCursos)

    for (i in 0 until listaCursoSistemas.size) {
        println("$i - ${listaCursoSistemas[i]}")
    }
}

fun recuperarListaCursoSistemas(lista: MutableList<String>): MutableList<String> {
    val listaSistemas: MutableList<String> = mutableListOf()

    for (item in lista) {
        if (item.contains("Sistemas")) {
            listaSistemas.add(item)
        }
    }
    return listaSistemas
}
