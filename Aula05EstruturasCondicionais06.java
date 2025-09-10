package academy.devdojo.pacotes.introducao;

public class Aula05EstruturasCondicionais06 {
    public static void main(String[] args) {
        // Utilizando switch e dados os valores de 1 a 7 imprima se é dia util ou final de semana
        // Considerando 1 como domingo

        int dia = 6;
        String diaDaSemana;

        switch (dia) {
            case 1:
                diaDaSemana = "FDS";
                break;
            case 2:
                diaDaSemana = "Dia util";
                break;
            case 3:
                diaDaSemana = "Dia util";
                break;
            case 4:
                diaDaSemana = "Dia util";
                break;
            case 5:
                diaDaSemana = "Dia util";
                break;
            case 6:
                diaDaSemana = "Dia util";
                break;
            case 7:
                diaDaSemana = "FDS";
                break;
            default:
                diaDaSemana = "Opção inválida";
                break;
        }
        System.out.println(diaDaSemana);
    }
}
