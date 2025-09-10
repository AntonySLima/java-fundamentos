package academy.devdojo.pacotes.introducao;

public class Aula06EstruturasDeRepeticao01 {
    public static void main(String[] args) {
        // while, do while, for
        int count = 0;
        while (count < 10) {
            System.out.println(++count);
        }

        // O do while executa o código pelo menos uma vez
        count = 0;
        do {
            System.out.println("Dentro do do while " + ++count);
        } while (count < 10);

        // For
        // Para o i = 0 enquanto i < 10, incrementando de 1 em 1, faça
        for (int i = 0;i < 10;i++) {
            System.out.println("For" + i);
        }
    }
}
