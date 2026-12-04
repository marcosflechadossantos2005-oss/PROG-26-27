package ud3.ejercicios.arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;

/** @author Flecha */
public class MontanaRusa {
    public static void main(String[] args) {
        int[] alturas = { 3, 2, 1, 2, 3 };

        System.out.println(contarPicos(alturas));
    }

    static int contarPicos(int[] alturas) {
        int picos = 0;
        int posicionAnterior = 0;
        int posicionSiguiente = 0;

        for (int i = 0; i < alturas.length; i++) {
            if (i == alturas.length - 1) {
                posicionSiguiente = alturas[0];
            } else {
                posicionSiguiente = alturas[i + 1];
            }
            if (i == 0) {
                posicionAnterior = alturas[alturas.length - 1];
            } else {
                posicionAnterior = alturas[i - 1];
            }
            if (alturas[i] > posicionAnterior && alturas[i] > posicionSiguiente) {
                picos++;
            }
        }

        return picos;
    }

    @Test
    public void testContarPicos_CasoBase() {
        int[] alturas = { 1, 2, 3, 2, 1 };
        assertEquals(1, contarPicos(alturas));
    }

    @Test
    public void testContarPicos_MultiplesPicos() {
        int[] alturas = { 1, 2, 3, 2, 1, 0, 1, 2, 3, 2, 1 };
        assertEquals(2, contarPicos(alturas));
    }

    @Test
    public void testContarPicos_PicoAlFinal() {
        int[] alturas = { 1, 2, 3, 4, 5 };
        assertEquals(1, contarPicos(alturas));
    }

    @Test
    public void testContarPicos_PicoEnInicio() {
        int[] alturas = { 5, 4, 3, 2, 3, 4, 4 };
        assertEquals(1, contarPicos(alturas));
    }

    @Test
    public void testContarPicos_MontañaCircularSinPicos() {
        int[] alturas = { 3, 2, 1, 2, 3 };
        assertEquals(0, contarPicos(alturas));
    }

    @Test
    public void testContarPicos_MontañaCircularConVariosPicos() {
        int[] alturas = { 3, 2, 1, 2, 1, 2, 1, 2, 3 };
        assertEquals(2, contarPicos(alturas));
    }

}
