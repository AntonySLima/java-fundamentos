package academy.devdojo.pacotes.introducao;

public class Aula06EstruturasDeRepeticao02 {
    public static void main(String[] args) {
        // Imprima todos os números pares até 1000000
        // Pra imprimir números pares preciso usar o resto da divisão i % 2 = 0
        // Se colocar o incremento de 2 em doi como i += 2, o código quebra pois se mudar o valor que i inicia como i=1, vamos ter os números impares ai
        for (int i = 0;i <= 1000000;i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}
