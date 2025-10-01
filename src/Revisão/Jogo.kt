package Revisão

class Jogo(
    var nome: String,
    var qtdFases: Int,
    var genero: String,
    var empresa:String,
    var qtdJogadoresOf:Int,
    var qtdJogadoresOn: Int)

{
    fun mostrar(){
        println(" --- Informações do Jogo --- ")
        println("Nome:${nome}")
        println("Quantidade de fases:${qtdFases}")
        println("Gênero:${genero}")
        println("Empresa:${empresa}")
        println("Quantidade de jogadores Of: ${qtdJogadoresOf}")
        println("Quantidade de jogadores On: ${qtdJogadoresOn}")
    }
}