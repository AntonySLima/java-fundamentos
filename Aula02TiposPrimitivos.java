package academy.devdojo.pacotes.introducao;

public class Aula02TiposPrimitivos {
    public static void main(String[] args) {
        // int, double. flot, char, byte, short, long, boolean
        // padrão cammel case

        int idade = (int) 20000000000L;
        long numeroGrande = (long) 123.45;
        double salarioDouble = 2000.0;
        float salarioFloat = 2500.0F;
        byte idadeByte = 127;
        boolean verdadeito = true;
        boolean falso = false;
        char caractere = '\u0220';
        String nome = "Antony";

        System.out.println("A idade é de " + idade + " anos ");
        System.out.println(caractere);
        System.out.println(idade);
        System.out.println(numeroGrande);
        System.out.println("Oi meu nome é " + nome);
    }
}

