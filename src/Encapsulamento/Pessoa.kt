package Encapsulamento

class Pessoa {
    var nome = "Desconhecido"
        set(value: String) {
            if (value.isNotBlank())
                field = value
            else
                println("Nome inválido!")
        }
        get() {
            val partes = field.split(" ")
            var resultado = ""
            for (palavra in partes) {
                if (palavra.isNotBlank()) {
                    resultado += palavra.replaceFirstChar { it.uppercase() } + " "
                }
            }
            return resultado.trim()
        }

    var idade = 0
        private set

    fun fazerAniv() {
        idade++
    }
}
