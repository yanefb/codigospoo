package Prava2

class Peca(private val nome: String, private val valor: Double) {

    fun listar() {
        println("Peça: $nome | Valor: R$ $valor")
    }
}