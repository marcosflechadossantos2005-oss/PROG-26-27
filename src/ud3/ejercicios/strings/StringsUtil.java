package ud3.ejercicios.strings;

public class StringsUtil {

    //Contar espacios en blanco
    public static int contarEspacios(String cad) {
        int espacios = 0;

        for (int i = 0; i < cad.length(); i++) {
            if (Character.isWhitespace(cad.charAt(i))) {
                espacios++;
            }
        }

        return espacios;
    }

    //invertir una cadena
    public static String invertirCadena(String cad) {
        String invertida = "";

        for (int i = (cad.length() - 1); i >= 0; i--) {
            invertida = invertida + (cad.charAt(i));
        }

        return invertida;
    }
}
