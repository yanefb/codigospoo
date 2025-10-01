package Prova

class Funcionario(
    var nome: String,
    var cargo: String,
    var horasExtras: Int,
    var salarioFixo: Double = 3200.0,
    var ferias: Int = 1800
){
    fun calcularSalarioTotal(): Double {
        return salarioFixo + (salarioFixo * 0.05 * horasExtras) + ferias

     }
}