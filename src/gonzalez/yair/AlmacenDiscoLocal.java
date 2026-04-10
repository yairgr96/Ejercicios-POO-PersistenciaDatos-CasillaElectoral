package gonzalez.yair;

public class AlmacenDiscoLocal implements Almacenable{

    private String datoGuardado = "";

    @Override
    public boolean guardar(String dato) {
        this.datoGuardado = dato;
        System.out.println("Guardando en C:/Users/Yair/Proyectos INFOTEC");
        return true;
    }

    @Override
    public String leer() {
        return "";
    }
}
