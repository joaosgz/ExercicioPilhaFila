import java.util.*;

public class VerificadorPalindromo {

    public static boolean ehPalindromo(String texto) {

        if (texto == null) {
            return false;
        }


        String textoNormalizado = Normalizador.normalizar(texto);


        if (textoNormalizado.isEmpty()) {
            return false;
        }


        Queue<Character> fila = new LinkedList<>();
        Stack<Character> pilha = new Stack<>();


        for (int i = 0; i < textoNormalizado.length(); i++) {
            char c = textoNormalizado.charAt(i);
            fila.add(c);      // Fila: ordem original
            pilha.push(c);     // Pilha: ordem inversa
        }

        return ComparadorPalindromo.comparar(fila, pilha);
    }
}