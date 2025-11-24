package complejidades;

import java.util.Arrays;

public class ComplejidadNLogN {
     public void ordenar() {
        int[] a = {50, 20, 40, 10, 30};
        Arrays.sort(a); // O(n log n)
        for (int x : a) {
            System.out.println(x);
        }
    }

}
