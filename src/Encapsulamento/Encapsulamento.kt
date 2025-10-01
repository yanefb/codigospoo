package Encapsulamento

fun main() {
    println("Aprendendo Encapsulamento")

    var contador = Contador(4)
    contador.aumentar()
    contador.aumentar()
    contador.aumentar()
    contador.aumentar()
    contador.aumentar()
    contador.aumentar()

    contador.mostrarContadorAtual()

    val aluno = Pessoa()

    aluno.nome = ""
    aluno.nome = "Caio Pereira"
    println(aluno.nome)

    aluno.fazerAniv()
    println(aluno.idade)

    val pessoa = Pessoa()
    pessoa.nome = "felizberto feliz"
    println(pessoa.nome)
    pessoa.nome = "yane bezerra"
    println(pessoa.nome)
    pessoa.nome = "julia amorim"
    println(pessoa.nome)


}