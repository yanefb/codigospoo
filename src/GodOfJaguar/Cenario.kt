package GodOfJaguar

class Cenario(
    var nome: String,
    var personagens: MutableList<Personagem>,
    var inimigo: MutableList<Inimigo>,
    var chefao: MutableList<Chefao>
) {

    fun listarPersonagens() {
        println("=== Personagens no cenário '$nome' ===")
        for (personagem in personagens) {
            println("- ${personagem.nome} (Vida: ${personagem.vida}, Level: ${personagem.level})")
        }
    }

    fun adicionarPersonagem(novoPersonagem: Personagem) {
        personagens.add(novoPersonagem)
        println("Personagem '${novoPersonagem.nome}' adicionado ao cenário.")
    }
}