package ud3.ejercicios.arrays;

import java.util.Arrays;
import java.util.Random;

/** @author Flecha */
public class DiagonalPrincipal {
    public static void main(String[] args) {
        int numFilas = 5;
        int numCols = 5;
        
        int[][] datos = matrizAleatoria(numFilas, numCols);

        int[] diagonal = elemntosDiagonalPrincipal(datos, numFilas);

        int sumaDiagonal = sumaDiagonal(diagonal);

        imprimir(datos);
        System.out.println("La diagonal principal es: " + Arrays.toString(diagonal));
        System.out.println("La suma de la diagonal principal es: " + sumaDiagonal);
    }

    static int[][] matrizAleatoria(int numFilas, int numCols) {
        Random rnd = new Random();
        int t[][] = new int[numFilas][numCols];
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t.length; j++) {
                t[i][j] = rnd.nextInt(10) + 1;
            }
        }
        return t;
    }

    static int[] elemntosDiagonalPrincipal(int[][] datos, int numFilas) {
        int[] diagonalPrincipal = new int[numFilas];

        for (int i = 0; i < datos.length; i++) {
            diagonalPrincipal[i] = datos[i][i];
        }

        return diagonalPrincipal;
    }

    static int sumaDiagonal(int[] diagonal) {
        int suma = 0;
        for (int i = 0; i < diagonal.length; i++) {
            suma += diagonal[i];
        }
        return suma;
    }

    static void imprimir(int[][] datos) {
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++)
                System.out.printf("%4d", datos[i][j]);
            System.out.println();
        }
    }
}
