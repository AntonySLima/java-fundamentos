package academy.devdojo.pacotes.introducao;

public class Aula07Arrays01 {
    public static void main(String[] args) {
        int[] idades = new int[3]; // É uma variavel do tipo reference que está fazendo referencia a um objeto em memória que tem 3 espaços
        idades[0] = 21;
        idades[1] = 15;
        idades[2] = 11;

        System.out.println(idades[0]);
        System.out.println(idades[1]);
        System.out.println(idades[2]);
    }
}
