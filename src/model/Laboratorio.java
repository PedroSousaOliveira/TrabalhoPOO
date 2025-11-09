package model;
public class Laboratorio extends Local {

    private int numComputadores;
    private String tipoLaboratorio;

    public Laboratorio(String nomeLocal, int capacidadeMaxima, String bloco,

                       int numComputadores, String tipoLaboratorio) {
        super(nomeLocal, capacidadeMaxima, bloco);
        this.numComputadores = numComputadores;
        this.tipoLaboratorio = tipoLaboratorio;
    }
    public int getNumComputadores() {
        return numComputadores;
    }
    public void setNumComputadores(int numComputadores) {
        this.numComputadores = numComputadores;
    }
       public String getTipoLaboratorio() {
        return tipoLaboratorio;
    }
    public void setTipoLaboratorio(String tipoLaboratorio) {
        this.tipoLaboratorio = tipoLaboratorio;
    }
}


// revisar e continuar amanha