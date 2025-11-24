    import complejidades.ComplejidadConstante;
    import complejidades.ComplejidadCuadrática;
    import complejidades.ComplejidadLineal;
    import complejidades.ComplejidadLogaritmica;
    import complejidades.ComplejidadNLogN;

    public class App {
        public static void main(String[] args) throws Exception {
            System.out.println("--------------ComplejidadConstante-----------");
            ComplejidadConstante ejemplo = new ComplejidadConstante();
            System.out.println(ejemplo.obtenerElemento());


            System.out.println("------------ComplejidadCuadrática-----------");
            ComplejidadCuadrática cuadrática = new ComplejidadCuadrática();
            cuadrática.imprimirPares();

            System.out.println("-----------ComplejidadLineal------------");
            ComplejidadLineal lineal = new ComplejidadLineal();
            lineal.imprimirElementos();


            System.out.println("-----------ComplejidadLogaritmica------------");
            int[] a = {10, 20, 30, 40, 50};
            ComplejidadLogaritmica c = new ComplejidadLogaritmica();
            System.out.println(c.buscar(a, 40));



            System.out.println("--------------ComplejidadNLogN-----------");
            ComplejidadNLogN logN = new ComplejidadNLogN();
            logN.ordenar();

        }


        
    }

