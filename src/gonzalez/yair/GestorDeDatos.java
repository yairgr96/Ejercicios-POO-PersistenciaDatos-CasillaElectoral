package gonzalez.yair;

public class GestorDeDatos {

    public static void main(String[] args) {

        Almacenable[] misAlmacenes = new Almacenable[2];

        misAlmacenes[0] = new AlmacenDiscoLocal();
        misAlmacenes[1] = new AlmacenNubeAWS();

        for (Almacenable almacen : misAlmacenes) {
            // 1. Llama al método guardar con el texto "ContraseñasDeUsuarios"

            almacen.guardar("ContraseñasDeUsuarios");

            // 2. Imprime lo que devuelve el método leer()
            System.out.println(almacen.leer());
        }



        System.out.println(misAlmacenes[0]);
        System.out.println(misAlmacenes[1]);
    }

}
