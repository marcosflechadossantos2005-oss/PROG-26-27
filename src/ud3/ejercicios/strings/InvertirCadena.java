package ud3.ejercicios.strings;

/** @author Flecha */
public class InvertirCadena {
    public static void main(String[] args) {
        String cad = "Hola Mundo";
        
        System.out.println(invertirCadena(cad));
    }

    static String invertirCadena(String cad) {
        String invertida = "";

        for (int i = (cad.length() - 1); i >= 0; i--) {
            invertida = invertida + (cad.charAt(i));
        }

        return invertida;
    }

    /**
     * for (int i = saludos.lenth() - 1; i >= 0; i--)
     *  sou(saludos.charAt(i));
     */
}
