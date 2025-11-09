package model;
import java.time.LocalDate;
public class Seminario extends Evento {



    private String tema;
    private String alunoApresentador;
    private String orientador;

    public Seminario(String titulo, LocalDate dataEvento, int duracaoEmHoras, double orcamento,
                     Local localDoEvento, String tema, String alunoApresentador, String orientador) {

        super(titulo, dataEvento, duracaoEmHoras, orcamento, localDoEvento);
        this.tema = tema;
        this.alunoApresentador = alunoApresentador;
        this.orientador = orientador;
    }
    public String getTema() {
        return tema;
    }
    public void setTema(String tema) {
        this.tema = tema;
    }
    public String getAlunoApresentador() {
        return alunoApresentador;
    }
    public void setAlunoApresentador(String alunoApresentador) {
        this.alunoApresentador = alunoApresentador;
    }
    public String getOrientador() {
        return orientador;
    }
    public void setOrientador(String orientador) {
        this.orientador = orientador;
    }
}