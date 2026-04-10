package gonzalez.yair.claseinterna;

public class CasillaElectoral {

    private String seccion;
    private int padronNominal;

    public CasillaElectoral(String seccion, int padronNominal){

        this.seccion = seccion;
        this.padronNominal = padronNominal;

    }

    public void procesarActa(int vA, int vB, int vN){

        ActaEscrutinio acta = new ActaEscrutinio(vA, vB, vN);

        if (acta.validarCaudreVotos()){

            System.out.println("Acta de la secion " + seccion + "procesada.");
            System.out.println("Cuadre exitoso!");

        }else {

            System.out.println("Inconsistencia en la seccion. " + seccion + " votos superan el padron");
        }

    }

    class ActaEscrutinio{

        int votosCandidatoA;
        int getVotosCandidatoB;
        int votosNulos;

        public ActaEscrutinio (int votosCandidatoA, int getVotosCandidatoB, int votosNulos){

            this.votosCandidatoA = votosCandidatoA;
            this.getVotosCandidatoB = getVotosCandidatoB;
            this.votosNulos = votosNulos;
        }

        public boolean validarCaudreVotos (){
            int totalVotos = votosCandidatoA + getVotosCandidatoB + votosNulos;

            if (totalVotos <= padronNominal) {
                return true;
            }

            return false;
        }
    }
}
