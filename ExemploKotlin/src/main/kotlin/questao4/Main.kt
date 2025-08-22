package questao4

import questao3.cat
import questao3.soma

fun main() {
    println(xpto(2, 3, ::soma))
    println(xpto("Jo", "ão", ::cat))
}

fun <X,Y,Z>xpto(x:X,y:Y,processa:(X,Y) ->Z):Z{
    return processa(x,y)

}