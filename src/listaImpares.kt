fun main(){
    var numeros = arrayListOf(501,1,2,3,4,5)
    var numerosImpares = numeros.filter { numeros -> numeros % 2 == 1}
    println(numerosImpares)
}