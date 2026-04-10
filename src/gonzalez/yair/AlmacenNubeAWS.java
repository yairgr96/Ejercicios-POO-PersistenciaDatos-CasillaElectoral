package gonzalez.yair;

public class AlmacenNubeAWS implements Almacenable, Seguro{

    private String datoGuardado;

    @Override
    public boolean guardar(String dato) {
        this.datoGuardado = dato;
        this.datoGuardado = this.encriptar(datoGuardado);
        System.out.println("Se subio a los servidores de Amazon S3");
        return true;
    }

    @Override
    public String leer() {
        return this.datoGuardado;
    }

    @Override
    public String encriptar(String datoGuardado) {
        return datoGuardado + " #%4bhth&mk09";
    }
}
