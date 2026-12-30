package edu.unl.cc.succession.business;

/**
 * Utilidad para verificar y generar números primos.
 * @author INTEGRANTE_1, INTEGRANTE_2, INTEGRANTE_3, INTEGRANTE_4
 */
public final class PrimeNumberUtility {

    private PrimeNumberUtility() {
        // Clase de utilidad: no debe instanciarse
    }

    public static boolean esPrimo(long n) {
        if (n < 2) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static long siguientePrimo(long n) {
        long candidato = (n < 2) ? 2 : n + 1;
        while (!esPrimo(candidato)) {
            candidato++;
        }
        return candidato;
    }
}