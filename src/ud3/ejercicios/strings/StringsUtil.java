package ud3.ejercicios.strings;

public class StringsUtil {

    //Contar espacios en blanco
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
