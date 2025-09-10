package academy.devdojo.pacotes.introducao;

public class Aula05EstruturasCondicionais05 {
    public static void main(String[] args) {
        byte diaDaSemana = 50;
        String nomeDia = "";
        // O switch só aceita char, int, byte, short, enum, String
        switch (diaDaSemana) {
            case 1:
                nomeDia = "Domingo";
                break;
            case 2:
                nomeDia = "Segunda-feira";
                break;
            case 3:
                nomeDia = "Terça-feira";
                break;
            case 4:
                nomeDia = "Quarta-feira";
                break;
            case 5:
                nomeDia = "Quinta-feira";
                break;
            case 6:
                nomeDia = "Sexta-feira";
                break;
            case 7:
                nomeDia = "Sábado";
                break;
            default:
                System.out.println("Dia inválido"); // Caso nenhum caso seja encontrado ele roda o default
                break;
        } // O switch vai imprimir a partir do valor que ele encontra se não for colocado o break após cada caso.
        System.out.println(nomeDia);

        char sexo = 'M';
        switch (sexo) {
            case 'M':
                System.out.println("Masculino");
                break;
            case 'F': { // Também é possivel utilizar um bloco de código após os : mas não é utilizado
                System.out.println("Feminino");
                break;
            }
            default:
                System.out.println("Sexo inválido");
                break;
        }
    }
}
