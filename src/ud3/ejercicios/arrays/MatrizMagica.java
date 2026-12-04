package ud3.ejercicios.arrays;

/** @author Flecha */
public class MatrizMagica {
    public static void main(String[] args) {
        int[][] entrada = {
            {1,1,1,1},
            {1,1,1,1},
            {1,1,1,1},
            {1,1,1,1}
        };
        

        System.out.println(esMagica(entrada));
    }

    static boolean esMagica(int[][] entrada) {
        boolean esMagica = false;
        int suma = 0;
        int valorEsperado = 0;

        if (entrada == null || entrada.length == 0 || entrada.length != entrada[0].length) {
            return false;
        }

        for (int i = 0; i < entrada.length; i++) {
            for (int j = 0; j < entrada.length; j++) {
                suma += entrada[i][j];
            }
            if (i == 0) {
                valorEsperado = suma;
            }
            if (suma == valorEsperado) {
                esMagica = true;
            } else {
                return false;
            }
            suma = 0;
        }

        for (int j = 0; j < entrada.length; j++) {
            for (int i = 0; i < entrada.length; i++) {
                suma += entrada[i][j];
            }
            if (suma == valorEsperado) {
                esMagica = true;
            } else {
                return false;
            }
            suma = 0;
        }

        return esMagica;
    }
}
