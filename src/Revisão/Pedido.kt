package Revisão

class Pedido(
    var cod:Int,
    var nomeCliente:String,
    var descricao:String

) {
    fun mostrar() {
        println("Código: $cod | Cliente: $nomeCliente | Pedido: $descricao")
    }
}