package main;
import model.*;
import java.time.LocalDate;

    public class Sistema {



            public static void main(String[] args) {
            System.out.println(">>> Iniciando Sistema de Eventos");
            Local sala201 = new Sala("Sala 201", 50, "Bloco B", "201-B", true);
            Local auditorio = new Auditorio("Auditório Principal", 300, "Bloco A", true, true);
            Local labEng = new Laboratorio("Laboratório de Engenharia", 25, "Bloco C", 15, "informática");

            Palestrante palestrante1 = new Palestrante("Dr. Ricardo Alves", "ricardo@usp.br", "USP");
            Instrutor instrutor1 = new Instrutor("Prof. Thiago Souza", "thiago.souza@ibmec.br", "Doutorado", "Java");
            Instrutor instrutor2 = new Instrutor("Profa. Beatriz Costa", "beatriz@ibmec.br", "Mestrado", "Banco de Dados");
            Organizador organizador1 = new Organizador("Carlos Mendonça", "carlos.m@ibmec.br", "Coordenador Geral");

            // consertar!!!!

            Palestra palestraIA = new Palestra(
                    "IA e Mercado de Trabalho",
                    LocalDate.of(2025, 11, 20),
                    3,
                    3500.00,
                    auditorio,
                    palestrante1
            );

            Minicurso minicursoSQL = new Minicurso(
                    "SQL Básico para Análise",
                    LocalDate.of(2025, 11, 22),
                    4,
                    1800.00,
                    labEng,
                    8,
                    "Notebook pessoal"
            );
            minicursoSQL.adicionarInstrutor(instrutor2);

            Seminario seminarioP1 = new Seminario(
                    "Apresentação Projetos P1",
                    LocalDate.of(2025, 11, 25),
                    4,
                    0.00,
                    sala201,
                    "Projetos de Software",
                    "Turma 01",
                    "Prof. Thiago Souza"
            );

            System.out.println(">>> Eventos criados com sucesso.");
            System.out.println("------------------------------------");
            System.out.println("Evento: " + palestraIA.getTitulo() + " | Local: " + palestraIA.getLocalDoEvento().getNomeLocal());
            System.out.println("Evento: " + minicursoSQL.getTitulo() + " | Local: " + minicursoSQL.getLocalDoEvento().getNomeLocal());
            System.out.println("Evento: " + seminarioP1.getTitulo() + " | Local: " + seminarioP1.getLocalDoEvento().getNomeLocal());
            System.out.println("------------------------------------");

            Participante aluno1 = new Participante("Ana Julia", "111.222.333-44", "ana.j@aluno.ibmec.br", "Eng. Software");
            Participante aluno2 = new Participante("Bruno Marques", "555.666.777-88", "bruno.m@aluno.ibmec.br", "Eng. Software");
            Participante aluno3 = new Participante("Carla Dias", "999.888.777-66", "carla.d@aluno.ibmec.br", "Ciência de Dados");

            System.out.println("Realizando inscrições...");

            palestraIA.adicionarInscrito(aluno1);
            palestraIA.adicionarInscrito(aluno2);
            palestraIA.adicionarInscrito(aluno3);

            minicursoSQL.adicionarInscrito(aluno1);
            minicursoSQL.adicionarInscrito(aluno3);

            System.out.println("------------------------------------");
            System.out.println("Relatório de Inscrições:");

            System.out.println("-> Evento: " + palestraIA.getTitulo());
            System.out.println("   Capacidade: " + palestraIA.getLocalDoEvento().getCapacidadeMaxima());
            System.out.println("   Inscritos: " + palestraIA.getInscritos().size());
            System.out.println("   Lista: " + palestraIA.getInscritos());

            System.out.println("-> Evento: " + minicursoSQL.getTitulo());
            System.out.println("   Capacidade: " + minicursoSQL.getLocalDoEvento().getCapacidadeMaxima());
            System.out.println("   Inscritos: " + minicursoSQL.getInscritos().size());
            System.out.println("   Lista: " + minicursoSQL.getInscritos());
            System.out.println("------------------------------------");
            System.out.println("Verificação Cruzada (Aluno):");
            System.out.println("O aluno " + aluno1.getNome() + " está inscrito em " + aluno1.getEventosInscritos().size() + " eventos.");
            System.out.println("O aluno " + aluno2.getNome() + " está inscrito em " + aluno2.getEventosInscritos().size() + " eventos.");

            System.out.println(">>> Fim do Teste. <<<");
        }
    }



