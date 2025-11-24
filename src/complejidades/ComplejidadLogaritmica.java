package complejidades;

public class ComplejidadLogaritmica {
    public int buscar(int[] a, int x) {
        int i = 0, j = a.length - 1;
        while (i <= j) {
            int m = (i + j) / 2;
            if (a[m] == x) return m;
            if (a[m] < x) i = m + 1;
            else j = m - 1;
        }
        return -1;
    }

}
