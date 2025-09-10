package academy.devdojo.pacotes.introducao;
/*
Crie variáveis para os campos descritos abaixo entre <> e imprima a seguinte mensagem:

Eu <nome>, morando no endereço <endereço>, confirmo que recebi o salário de <salario>, na data <data>.
 */


import java.time.LocalDate;

public class Aula03TiposPrimitivosExercicio {
    public static void main(String[] args) {
        String nome = "Antony";
        String endereco = "Avenida da Saudade 181, Apto 62";
        double salario = 2355.55;
        String dataRecebimentoSalario = "11/01/2025";
        String mensagem = "Eu " + nome + " morando no endereço " + endereco + ", confirmo que recebi o salário de " + salario + ", na data " + dataRecebimentoSalario;

        System.out.println(mensagem);
    }
}
