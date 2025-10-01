package JaguarFit.Menu

import JaguarFit.JaguarFit

class MenuAluno {
    fun mostrarMenu(jaguarFit: JaguarFit){
        print("Digite o ID do aluno: ")
        val id = readln().toInt()
        val aluno = jaguarFit.buscarAluno(id)

        if (aluno == null) {
            println("Aluno não encontrado!")
        } else {
            println("Bem-vindo, aluno!")
            aluno.mostrarTreinos()
        }
    }
}