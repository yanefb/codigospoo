package Encapsulamento

class Contador {
    private var cont = 0
    var teto = 0

    constructor(Teto: Int){
        this.teto = teto
    }

    fun zerar(){
            cont = 0
        }

    fun aumentar(){
        cont++
        checarTeto()
    }

    private fun checarTeto(){
        if (cont>teto)
            zerar()
    }

    fun mostrarContadorAtual(){
        println("Contador: ${cont}")
    }


}
