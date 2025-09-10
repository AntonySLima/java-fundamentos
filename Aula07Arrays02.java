package academy.devdojo.pacotes.introducao;

public class Aula07Arrays02 {
    public static void main(String[] args) {
        // Padrões de inicialização de tipos de varíavel
        // byte, short, int, long, float e double 0
        // char '\u0000' ' '
        // boolean false
        // String null

        String[] nomes = new String[4]; // É uma variavel do tipo reference que está fazendo referencia a um objeto em memória que tem 3 espaços
        nomes[0] = "Antony";
        nomes[1] = "Nathalia";
        nomes[2] = "Yago";
        nomes[3] = "Jonathan";

        // for é ideal para iterar sobre o array
        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }

        // Se declararmos novamente o array, perdemos a posição do antigo na memória
        nomes = new String[5];
        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
    }
}
