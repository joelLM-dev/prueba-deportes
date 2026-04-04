//integrantes 
//daner guzman olivares(202401368) 
//joel luizaga merino (202401349)
//kelvin victor mejia acero(202405779)
import java.util.*;

public class NumeroFeliz1368 {

    //Código de las soluciones anteriores 
    private static int sumaCuadrados(int n) {
        int suma = 0;
        while (n > 0) {
            int d = n % 10;
            suma += d * d;
            n /= 10;
        }
        return suma;
    }

    public static boolean esFelizRecursivo(int n, Set<Integer> visitados) {
        if (n == 1) return true;
        if (visitados.contains(n)) return false;
        visitados.add(n);
        return esFelizRecursivo(sumaCuadrados(n), visitados);
    }

    public static boolean esFelizIterativo(int n) {
        Set<Integer> visitados = new HashSet<>();
        while (n != 1 && !visitados.contains(n)) {
            visitados.add(n);
            n = sumaCuadrados(n);
        }
        return n == 1;
    }

    private static Map<Integer, Boolean> cache = new HashMap<>();
    public static boolean esFelizMemo(int n) {
        if (n == 1) return true;
        if (cache.containsKey(n)) return cache.get(n);

        Set<Integer> visitados = new HashSet<>();
        int original = n;

        while (n != 1 && !visitados.contains(n)) {
            if (cache.containsKey(n)) {
                boolean resultado = cache.get(n);
                cache.put(original, resultado);
                return resultado;
            }
            visitados.add(n);
            n = sumaCuadrados(n);
        }

        boolean resultado = (n == 1);
        for (int v : visitados) {
            cache.put(v, resultado);
        }
        return resultado;
    }

    //  Método para ejecutar pruebas 
    private static void probarRango(int inicio, int fin) {
        System.out.println("\n=== Rango: " + inicio + " a " + fin + " ===");

        // Recursivo
        long t1 = System.nanoTime();
        for (int i = inicio; i <= fin; i++) {
            esFelizRecursivo(i, new HashSet<>());
        }
        long t2 = System.nanoTime();
        System.out.println("Recursivo: " + (t2 - t1) / 1_000_000.0 + " ms");

        // Iterativo
        long t3 = System.nanoTime();
        for (int i = inicio; i <= fin; i++) {
            esFelizIterativo(i);
        }
        long t4 = System.nanoTime();
        System.out.println("Iterativo: " + (t4 - t3) / 1_000_000.0 + " ms");

        // hashmap
        long t5 = System.nanoTime();
        for (int i = inicio; i <= fin; i++) {
            esFelizMemo(i);
        }
        long t6 = System.nanoTime();
        System.out.println("Hashmap: " + (t6 - t5) / 1_000_000.0 + " ms");
    }

    public static void main(String[] args) {
        int[] rangos = {100, 500, 1000, 2000, 5000, 10000, 20000, 
                50000, 100000, 200000, 500000, 1000000, 2000000, 5000000, 10000000};

        for (int r : rangos) {
            probarRango(1, r);
        }
    }
}