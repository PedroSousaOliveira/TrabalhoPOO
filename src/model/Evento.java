package model;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


 public abstract class Evento {

    private String titulo;
    private LocalDate dataEvento;
    private int duracaoEmHoras;
    private double orcamento;
    private Local localDoEvento;
    private List<Participante> inscritos;




    public Evento(String titulo, LocalDate dataEvento, int duracaoEmHoras, double orcamento, Local localDoEvento) {
        this.titulo = titulo;
        this.dataEvento = dataEvento;
        this.duracaoEmHoras = duracaoEmHoras;
        this.orcamento = orcamento;
        this.localDoEvento = localDoEvento;
        this.inscritos = new ArrayList<>();
    }



    public boolean adicionarInscrito(Participante participante) {
        int capacidade = this.localDoEvento.getCapacidadeMaxima();
        int totalInscritos = this.inscritos.size();

        if (totalInscritos < capacidade) {
            this.inscritos.add(participante);
            participante.getEventosInscritos().add(this);
            return true;
        } else {
            return false;
        }
    }
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getDataEvento() {
        return dataEvento;
    }
    public void setDataEvento(LocalDate dataEvento) {
        this.dataEvento = dataEvento;
        }
    public int getDuracaoEmHoras() {
        return duracaoEmHoras;
      }
      public void setDuracaoEmHoras(int duracaoEmHoras) {
        this.duracaoEmHoras = duracaoEmHoras;
    }
      public double getOrcamento() {
        return orcamento;
       }
    public void setOrcamento(double orcamento) {
        this.orcamento = orcamento;
     }
     public Local getLocalDoEvento() {
        return localDoEvento;
    }
    public void setLocalDoEvento(Local localDoEvento) {
          this.localDoEvento = localDoEvento;
      }
       public List<Participante> getInscritos() {
        return inscritos;



    }
}
