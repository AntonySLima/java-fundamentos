package academy.devdojo.pacotes.introducao;

public class Aula06EstruturasDeRepeticao05 {
    // Dado o valor de um carro descubra em quantas vezes ele pode ser parcelado
    // Condição valorParcela >= 1000, por exemplo um carro de 40000 pode ser parcelado em 40 vezes
    // Passar o valor de um carro e dividir pelo valorParcela se a parcela for maior do que 1000

    public static void main(String[] args) {
        double valorCarro = 40000; // Dou um valor pro carro

        for (int parcela = (int) valorCarro; parcela >= 1; parcela--) {
            double valorParcela = valorCarro / parcela; // Crio a variavel valorParcela e guardo o valorCarro / Parcela
            if (valorParcela < 1000) {
                continue;
            }
            System.out.println(parcela + " Parcelas de " + valorParcela);
        }
    }
}
