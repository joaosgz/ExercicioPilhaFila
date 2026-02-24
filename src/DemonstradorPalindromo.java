import java.util.*;

public class DemonstradorPalindromo {

    public static void demonstrar(String texto) {
        System.out.println("\nTEXTO ORIGINAL: \"" + texto + "\"");


        System.out.println("\nPASSO 1: NORMALIZAÇÃO");
        String textoNormalizado = Normalizador.normalizar(texto);
        System.out.println("   Removendo caracteres não alfanuméricos e convertendo para minúsculas:");
        System.out.println("   Resultado: \"" + textoNormalizado + "\"");

        if (textoNormalizado.isEmpty()) {
            System.out.println("Texto vazio após normalização - não é palíndromo");
            return;
        }


        System.out.println("\nPASSO 2: PREENCHENDO ESTRUTURAS");
        Queue<Character> fila = new LinkedList<>();
        Stack<Character> pilha = new Stack<>();

        System.out.println("   Adicionando caracteres na FILA (FIFO) e na PILHA (LIFO):");
        for (int i = 0; i < textoNormalizado.length(); i++) {
            char c = textoNormalizado.charAt(i);
            fila.add(c);
            pilha.push(c);
            System.out.printf("   Caractere '%c' -> Fila: %s | Pilha: %s%n",
                    c, fila, pilha);
        }


        System.out.println("\nPASSO 3: COMPARAÇÃO");
        System.out.println("   Comparando Fila.remove() vs Pilha.pop():");

        boolean resultado = ComparadorPalindromo.compararComDebug(new LinkedList<>(fila), new Stack<>() {{ addAll(pilha); }});


        System.out.println("\nPASSO 4: RESULTADO FINAL");
        System.out.println("   \"" + texto + "\"");
        System.out.println("   " + (resultado ? "É UM PALÍNDROMO!" : "NÃO É UM PALÍNDROMO!"));

    }
}