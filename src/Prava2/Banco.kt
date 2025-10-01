package Prava2

class Banco(private var saldo: Int) {

    fun depositar (valor:Int){

        if(valor>0) {
            saldo += valor
            println("Deposito realizado com sucesso")
        }
    }

    fun sacar (valor: Int){
        if(saldo>0 && valor<saldo){
            saldo -= valor
            println("Saque de $valor Realizado com Sucesso")
        }else {
            println("Saldo Insuficiente")

        }

    }
    fun verSaldo(){
        println("Saldo atual é $saldo")

    }
}