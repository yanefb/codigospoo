package Revisão

////Questão 1
//class Aluno(
//    var Nome:String,
//    var idade: Int,
//    var alt: Double
//)
//
//fun main(){
//    var aluno1 = Aluno("Yane", 26,1.60)
//    var aluno2 = Aluno ("Bruno", 30, 1.78)
//
//}
//
////Questão 2
//
//class Moto (
//    var placa:String,
//    var Ano: Int,
//    var Modelo: String,
//    var cor: String
//)
//
//fun main() {
//    var moto1  = Moto("UHN-1234", 2025, "R-15", "Preto")
//    var moto1  = Moto("TNC-4321", 2023, "R-15", "Vermelha")
//}

//Questão 3

//fun main() {
//    var produtoA = Produto("PS5","Video game",3500.0)
//    var produtoB = Produto( "Caixa JBL","Eletronico", 170.0)
//
//    produtoA.mostrar()
//    produtoB.mostrar()
//}

//Questão 4
//fun main(){
//    var jogo1 = Jogo("Super Mario", 10, "ação", "Nitendo", 0, 1000)
//    var jogo2 = Jogo("GTA VI", 1000,"Ação Bagunça", "RockStars", 100, 5000000)
//
//    jogo1.mostrar()
//    jogo2.mostrar()
//
//
//}

//Questão 5

//fun main() {
//    println("Digite seu nome: ")
//    val nome = readln()
//
//    println("Digite seu cargo: ")
//    val cargo = readln()
//
//    println("Digite horas extras trabalhadas: ")
//    var horaE = readln().toInt()
//
//    val funcionario = Funcionario7(nome, cargo, horaE = horaE)
//
//    println("O salário total é: R$ ${funcionario.salarioTotal()}")
//}


//Questão 6

fun main() {
    // Criando 2 pedidos
    val pedido1 = Pedido(101, "Maria", "2 Pizzas de Calabresa")
    val pedido2 = Pedido(102, "João", "1 Hambúrguer + 1 Refri")

    println("---- Pedidos Iniciais ----")
    pedido1.mostrar()
    pedido2.mostrar()

    // Alterando nome e descrição
    pedido1.nomeCliente += " Silva"   // acrescenta sobrenome
    pedido1.descricao = "3 Pizzas de Calabresa"

    pedido2.nomeCliente += " Souza"
    pedido2.descricao = "2 Hambúrgueres + 2 Refri"

    println("\n---- Pedidos Alterados ----")
    pedido1.mostrar()
    pedido2.mostrar()
}


