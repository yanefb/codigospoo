package JaguarBank

class Conta (
    var agencia: Int,
    var numero: Int,
    var titular: String,
    var saldo: Double = 0.0
) {
    val extratos: MutableList<Extrato> = mutableListOf()

    private fun registrar(data: String, descricao: String, valor: Double) {
        extratos.add(Extrato(data, descricao, valor))
    }

    fun mostrarDados() {
        println("------------------")
        println("Numero: $numero")
        println("Titular: $titular")
        println("Saldo: R$ $saldo")
        println("------------------")
    }

    fun depositar(valor: Double) {
        if (valor > 0) {
            saldo += valor
            registrar("Hoje", "Depósito", valor) // você define a string da data
            println("Depositado R$ $valor com sucesso!")
        } else {
            println("Valor inválido.")
        }
    }

    fun sacar(valor: Double) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor
            registrar("Hoje", "Saque", -valor)
            println("Saque de R$ $valor realizado!")
        } else {
            println("Saldo insuficiente ou valor inválido.")
        }
    }

    fun transferir(valor: Double, contaDestino: Conta) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor
            registrar("Hoje", "Transferência para ${contaDestino.titular}", -valor)
            contaDestino.depositar(valor)
            println("Transferido R$ $valor para ${contaDestino.titular}")
        } else {
            println("Saldo insuficiente ou valor inválido.")
        }
    }

    fun listarExtratos() {
        println("=== Extratos da conta de $titular ===")
        if (extratos.isEmpty()) {
            println("Sem movimentações.")
        } else {
            for (e in extratos) {
                println("${e.data} | ${e.descricao} | R$ ${e.valor}")
            }
        }
    }

    fun listarUltimosDoisExtratos() {
        println("=== Últimos 2 Extratos de $titular ===")
        val ultimos = extratos.takeLast(2)
        if (ultimos.isEmpty()) {
            println("Sem movimentações.")
        } else {
            for (e in ultimos) {
                println("${e.data} | ${e.descricao} | R$ ${e.valor}")
            }
        }
    }
}



