package academy.devdojo.pacotes.introducao;

public class Aula05EstruturasCondicionais04 {
    public static void main(String[] args) {
        double salarioAnual = 70000;
        double porcentagemImposto;

        if (salarioAnual <= 34712) {
            porcentagemImposto = 9.70;
        } else if (salarioAnual >= 34713 && salarioAnual <= 68507) { // É bom colocar dentro do else if as faixas apesar de poder colocar somente a segunda condição pois facilita a leitura
            porcentagemImposto = 37.35;
        } else {
            porcentagemImposto = 49.50;
        }

        double valorImposto = (salarioAnual * (porcentagemImposto / 100));
        double salarioLiquido = salarioAnual - valorImposto;

        System.out.println(salarioLiquido + " " + valorImposto);
    }
}
