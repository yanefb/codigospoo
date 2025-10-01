package Revisao2

class Missao(var descricao: String) {
    companion object{
        var pontuaçãoGlobal: Int = 0
        var numMissao: Int = 0

        fun mostrarPontuação(){
            if(numMissao == 3){
                println("Pontuaçao atual é de $pontuaçãoGlobal ")
                numMissao=0
            }
        }
    }

    fun concluir(){
        pontuaçãoGlobal+=100
        numMissao+=1
    }


}