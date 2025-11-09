package model;
public abstract class Local {
    private String nomeLocal;
    private int capacidadeMaxima;
    private String bloco;

    public Local(String nomeLocal, int capacidadeMaxima, String bloco) {
        this.nomeLocal = nomeLocal;
        this.capacidadeMaxima = capacidadeMaxima;
        this.bloco = bloco;
    }
    public String getNomeLocal() {
        return nomeLocal;
    }
       public void setNomeLocal(String nomeLocal) {
        this.nomeLocal = nomeLocal;
    }

       public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }
       public void setCapacidadeMaxima(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }
       public String getBloco() {
        return bloco;
    }
    public void setBloco(String bloco) {
        this.bloco = bloco;



         }
}