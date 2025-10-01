package Prava2

class Arqueiro(private var flechas:Int) {

    fun atirarFlecha(qtd:Int=5){
        flechas-=qtd
        if(flechas <=0){
            flechas=0
            println("Viiiiixe, acabou as flechas")
        }else{
            println("Resta $flechas")
        }
    }


    fun coletarFlecha(qtd: Int){
        flechas+=qtd
        if(flechas >=20){
            flechas = 20
            println("Maximo de flechas")
        }else{
            println("Resta $flechas de flechas")
        }
    }

}