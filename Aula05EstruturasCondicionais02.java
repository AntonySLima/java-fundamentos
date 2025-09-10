package academy.devdojo.pacotes.introducao;

public class Aula05EstruturasCondicionais02 {
    public static void main(String[] args) {
        // idade < 15 categoria infantil
        // idade >= 15 && idade < 18 categoria juvenil
        // idade >= 18 categoria adulto

        int idade = 20;
        String categoria;

        // Quando o compilador verifica que o if é verdadeiro ele nem passa pelas outras comparações
        if (idade < 15) {
            categoria = "Categoria infantil";
        } else if (idade < 18) {
            categoria = "Categoria juvenil";
        } else {
            categoria = "Categoria adulta";
        }
        // É possivel utilizar operador ternario com else if, mas não é *recomendado*
        categoria = idade < 15 ? "Categoria infantil" : idade < 18 ? "Categoria juvenil" : "Categoria adulta";

        System.out.println(categoria);
    }
}
