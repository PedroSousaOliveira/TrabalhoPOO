package model;
import java.time.LocalDate;

public class Palestra extends Evento {
    private Palestrante palestranteConvidado;
    public Palestra(String titulo, LocalDate dataEvento, int duracaoEmHoras, double orcamento,
                    Local localDoEvento, Palestrante palestranteConvidado)
    {
        super(titulo, dataEvento, duracaoEmHoras, orcamento, localDoEvento);
        this.palestranteConvidado = palestranteConvidado;
    }
    public Palestrante getPalestranteConvidado() {
        return palestranteConvidado;
    }
    public void setPalestranteConvidado(Palestrante palestranteConvidado) {
        this.palestranteConvidado = palestranteConvidado;
    }
}