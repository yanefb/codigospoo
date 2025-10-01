package Revisao2

class Loja(private var itensDisponiveis: MutableList<String>) {

    fun addItens(item: String){
        itensDisponiveis.add(item)
    }

    fun removerItens(item: String){
        itensDisponiveis.remove(item)
    }

    fun listarItens(){
        for(i in itensDisponiveis){
            println(i);
        }
    }
}