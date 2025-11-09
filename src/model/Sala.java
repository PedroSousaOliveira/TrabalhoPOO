package model;
public class Sala extends Local {

    private String numeroSala;
    private boolean possuiMultimidia;

    public Sala(String nomeLocal, int capacidadeMaxima, String bloco,
                String numeroSala, boolean possuiMultimidia) {
        super(nomeLocal, capacidadeMaxima, bloco);
        this.numeroSala = numeroSala;
        this.possuiMultimidia = possuiMultimidia;
    }

    public String getNumeroSala() {
        return numeroSala;
    }

    public boolean isPossuiMultimidia() {
        return possuiMultimidia;
    }
    public void setNumeroSala(String numeroSala) {
        this.numeroSala = numeroSala;
    }
    public void setPossuiMultimidia(boolean possuiMultimidia) {
        this.possuiMultimidia = possuiMultimidia;


    }
}