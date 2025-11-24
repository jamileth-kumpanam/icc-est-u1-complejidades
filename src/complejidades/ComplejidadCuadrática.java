package complejidades;

public class ComplejidadCuadrática {
    public void imprimirPares() {
        int[] a = {1, 2, 3, 4, 5};

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                System.out.println("Par: (" + a[i] + ", " + a[j] + ")");
            }
        }
    }
}
