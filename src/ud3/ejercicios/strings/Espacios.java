package ud3.ejercicios.strings;

/** @author Flecha */
public class Espacios {
    public static void main(String[] args) {
        String cad = "Me llamo Marcos Flecha Dos Santos";

        System.out.println(contarEspacios(cad));
    }

    static int contarEspacios(String cad) {
        int espacios = 0;

        for (int i = 0; i < cad.length(); i++) {
            if (Character.isWhitespace(cad.charAt(i))) {
                espacios++;
            }
        }

        return espacios;
    }
}
