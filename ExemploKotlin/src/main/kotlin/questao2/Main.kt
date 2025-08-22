package questao2

import kotlin.collections.iterator

//imprima seu conteúdo conforme mostrado na saída.
fun main (){
    val familiaMap: MutableMap<String, String> = mutableMapOf(Pair("Pai",
        "Pedro"), Pair("Mãe", "Marcela"),
        Pair("Filho", "João"),
        Pair("Caçula", "Cadu"),
        Pair("Pet", "Paçoca"))

for( item in familiaMap){
    println("${item.toPair().first}: ${item.toPair().second} "  )
}


}

