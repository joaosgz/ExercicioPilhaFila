public class Normalizador {

    public static String normalizar(String texto) {
        if (texto == null || texto.isEmpty()) {
            return "";
        }

        return texto.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    }

    public static boolean isAlfanumerico(char c) {
        return Character.isLetterOrDigit(c);
    }
}