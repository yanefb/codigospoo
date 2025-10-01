package JaguarFit.Menu

import JaguarFit.JaguarFit

class MenuPrincipal {
    private val menuAluno = MenuAluno()
    private val menuInstrutor = MenuInstrutor()

    fun mostrarMenu(jaguarFit: JaguarFit) {
        var opcao: Int
        do {
            println("\n=== Bem vindos a Jaguar Fit ===")
            println("1 - Acesso Aluno")
            println("2 - Acesso Instrutor")
            println("0 - Sair")

            print("Escolha uma opção: ")
            opcao = readln().toInt()

            when(opcao){
                1 -> menuAluno.mostrarMenu(jaguarFit)
                2 -> menuInstrutor.mostrarMenu(jaguarFit)
            }
        } while (opcao != 0)
    }
}