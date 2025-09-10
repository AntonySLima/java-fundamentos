package academy.devdojo.pacotes.introducao;

public class Aula05EstruturasCondicionais03 {
    public static void main(String[] args) {
        double salario = 3000;
        // Doar se salario for maior que 5000
        String mensagemDoar = "Eu vou doar 500";
        String mensagemNaoDoar = "Sou pobreta";
        String resultado = salario > 5000 ? mensagemDoar : mensagemNaoDoar; // Operador ternario, a sintaxe é condição ? verdadeiro : falso

        /* Essa aqui seria a maneira tradicional de fazer esse código
        if (salario > 5000) {
            resultado = mensagemDoar;
        } else {
            resultado = mensagemNaoDoar;
        }
        */

        System.out.println(resultado);
    }
}
