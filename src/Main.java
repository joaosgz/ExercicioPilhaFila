import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> testes = Arrays.asList(
                "A man, a plan, a canal: Panama",
                "race a car",
                "12321",
                "Subi no onibus",
                "Anotaram a data da maratona",
                "Hello World",
                "A base do teto desaba",
                " ",
                ".,",
                "Socorram-me, subi no ônibus em Marrocos"
        );

        System.out.println("VERIFICADOR DE PALÍNDROMOS");
        System.out.println("=".repeat(60));

        for (String teste : testes) {
            boolean resultado = VerificadorPalindromo.ehPalindromo(teste);
            System.out.printf("'%-45s' -> %s%n", teste, resultado ? "É PALÍNDROMO" : "NÃO é palíndromo");
        }


        System.out.println("\n" + "=".repeat(60));
        System.out.println("DEMONSTRAÇÃO PASSO A PASSO");
        System.out.println("=".repeat(60));

        DemonstradorPalindromo.demonstrar("A man, a plan, a canal: Panama");
    }
}