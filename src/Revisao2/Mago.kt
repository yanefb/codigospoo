package Revisao2

class Mago ( private var mana: Int = 50) {

    fun gastarMana(qtd: Int ) {
    mana-=qtd
        if(mana <=0){
            mana=0
            println("Mago sem mana")
        }else{
            println("Resta $mana")
        }
    }

    fun recuperarMana(qtd: Int){
        mana+=qtd
        if(mana >=100){
            mana = 100
            println("Mago com mana maxima")
        }else{
            println("Resta $mana de mana")
        }
    }
}