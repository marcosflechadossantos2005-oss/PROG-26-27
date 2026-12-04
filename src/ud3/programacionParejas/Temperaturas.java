package ud3.programacionParejas;

public class Temperaturas {

    static double media(int[] t) {
        double suma = 0;

        if (t.length == 0) {
            return 0;
        }

        for (int i = 0; i < t.length; i++) {
            suma += t[i];
        }

        return suma / t.length;
    }

    static int maxima(int[] t) {
        int maximo = Integer.MIN_VALUE;
        if (t.length == 0) {
            return 0;
        }
        for (int numero : t) {
            if (numero > maximo)
                maximo = numero;
        }
        return maximo;
    }

    static int minima(int[] t) {
        int minima = Integer.MAX_VALUE;
        if (t.length == 0) {
            return 0;
        }
        for (int numero : t) {
            if (numero < minima)
                minima = numero;
        }
        return minima;
    }

    static int amplitudTermica(int[] t) {

        if (t.length == 0) {
            return 0;
        }
        int media = maxima(t) - minima(t);
        Math.abs(media);

        return media;
    }

    static int diaMasCaluroso(int[] t) {
        if (t == null) {
            return -1;
        }
        int tempMasAlta = 0;
        int posicion = 0;
        for (int i = 0; i < t.length; i++) {
            if (t[i] > tempMasAlta) {
                tempMasAlta = t[i];
                posicion = i + 1;
            }
        }
        return posicion;
    }

    static int contarHeladas(int[] t) {
        int heladas = 0;
        for (int i = 0; i < t.length; i++) {
            if (t[i] < 0) {
                heladas++;
            }
        }
        return heladas;
    }

    static boolean hayHelada(int[] t) {
        if (contarHeladas(t) > 0) {
            return true;
        }
        return false;
    }

    static int[] diasSobreMedia(int[] t) {

        int longitud = 0;
        int[] tAux = new int[longitud];
        
        for (int i = 0; i < t.length; i++) {
            if (t[i] > media(t)) {
                longitud++;
                tAux[i] = t[i];
            }
        }

        return tAux;
    }

    public static void main(String[] args) {
        int[] t = {12, 15, 9, -2, 0, 15, 4};
        System.out.println("Media: " + media(t));
        System.out.println("Máxima: " + maxima(t) + "  Mínima: " + minima(t));
        System.out.println("Día más caluroso: " + diaMasCaluroso(t));
    }
}