package academy.devdojo.pacotes.introducao;

public class Aula05EstruturasCondicionais01 {
    public static void main(String[] args) {
        int saldoBancario = 5000;
        saldoBancario -= 500;
        boolean consegueComprarPlaystation = saldoBancario >= 5000; // Em alguns casos colocamos a condição em uma variavel booleana ao invés de simplesmente colocar no if

        // O if só pode retornar true or false
        if (consegueComprarPlaystation) {
            System.out.println("Consegue comprar o ps5");
        } else {
            System.out.println("É pobre rapaz");
        }

        // Operador ! de negação é a mesma coisa de usar consegueComprarPlaystation == false
        if (!consegueComprarPlaystation) {
            System.out.println("É pobreta");
        }

        // Nunca devemos passar = false dentro do if porque assim ele nunca vai executar
        boolean c = false;
        if (c == true) {
            System.out.println("Dentro de algo que nunca deve ser feito");
        }
    }
}
