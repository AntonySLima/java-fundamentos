package academy.devdojo.pacotes.introducao;

public class Aula06EstruturasDeRepeticao04 {
    // Dado o valor de um carro descubra em quantas vezes ele pode ser parcelado
    // Condição valorParcela >= 1000, por exemplo um carro de 40000 pode ser parcelado em 40 vezes
    // Passar o valor de um carro e dividir pelo valorParcela se a parcela for maior do que 1000

    public static void main(String[] args) {
        double valorCarro = 40000; // Dou um valor pro carro

        for (int parcela = 1; parcela <= valorCarro ; parcela++) { // Começo com uma parcela, pois não tem como começar com menos, enquanto a parcela for menos que o carro eu incremento +1 parcela
            double valorParcela = valorCarro / parcela; // Crio a variavel valorParcela e guardo o valorCarro / Parcela
            if (valorParcela < 1000) { // Pego só os planos parcelamentos acima de 1000
                continue;
            }
            System.out.println(parcela + " Parcelas de " + valorParcela);
        }
    }
}
