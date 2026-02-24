import java.util.Queue;
import java.util.Stack;

public class ComparadorPalindromo {

    public static boolean comparar(Queue<Character> fila, Stack<Character> pilha) {
        // Verifica se as estruturas não são nulas
        if (fila == null || pilha == null) {
            return false;
        }

        // Se os tamanhos forem diferentes, não pode ser palíndromo
        if (fila.size() != pilha.size()) {
            return false;
        }

        // Compara caractere por caractere
        while (!fila.isEmpty() && !pilha.isEmpty()) {
            char charFila = fila.remove();   // Remove da fila (primeiro da fila)
            char charPilha = pilha.pop();     // Remove da pilha (último inserido)

            if (charFila != charPilha) {
                return false;
            }
        }

        return true;
    }

    public static boolean compararComDebug(Queue<Character> fila, Stack<Character> pilha) {
        if (fila == null || pilha == null) {
            System.out.println("Estruturas nulas!");
            return false;
        }

        System.out.println("Iniciando comparação:");
        System.out.println("Fila inicial: " + fila);
        System.out.println("Pilha inicial: " + pilha);

        boolean resultado = true;
        int passo = 1;


        Queue<Character> filaCopia = new java.util.LinkedList<>(fila);
        Stack<Character> pilhaCopia = new Stack<>();
        pilhaCopia.addAll(pilha);

        while (!filaCopia.isEmpty() && !pilhaCopia.isEmpty()) {
            char charFila = filaCopia.remove();
            char charPilha = pilhaCopia.pop();

            System.out.printf("Passo %d: Fila='%c' | Pilha='%c' -> %s%n",
                    passo++, charFila, charPilha,
                    (charFila == charPilha) ? "✓" : "✗");

            if (charFila != charPilha) {
                resultado = false;
                break;
            }
        }

        System.out.println("Resultado da comparação: " + (resultado ? "É PALÍNDROMO" : "NÃO é palíndromo"));
        return resultado;
    }
}