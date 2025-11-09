package model;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Minicurso extends Evento {
    private int cargaHoraria;
    private String materiaisDeApoio;
    private List<Instrutor> instrutores;

    public Minicurso(String titulo, LocalDate dataEvento, int duracaoEmHoras, double orcamento,


                     Local localDoEvento, int cargaHoraria, String materiaisDeApoio) {

        super(titulo, dataEvento, duracaoEmHoras, orcamento, localDoEvento);
        this.cargaHoraria = cargaHoraria;
        this.materiaisDeApoio = materiaisDeApoio;
        this.instrutores = new ArrayList<>();
    }
    public void adicionarInstrutor(Instrutor instrutor) {
        this.instrutores.add(instrutor);
    }
    public List<Instrutor> getInstrutores() {
        return instrutores;
    }
    public int getCargaHoraria() {
        return cargaHoraria;
    }
    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
    public String getMateriaisDeApoio() {
        return materiaisDeApoio;
    }
    public void setMateriaisDeApoio(String materiaisDeApoio) {
        this.materiaisDeApoio = materiaisDeApoio;


    }
}
