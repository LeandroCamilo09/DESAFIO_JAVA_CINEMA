package models;

import java.time.LocalTime;

public class Filme {
    private String nome;
    private LocalTime horario;
    private String autores;

    public Filme() {
    }

    public Filme(String nome, LocalTime horario, String autores) {
        this.nome = nome;
        this.horario = horario;
        this.autores = autores;
    }

    public float horaDoFilme(){
        int hora = horario.getHour();
        int minuto = horario.getMinute();
        float horaCerta = hora + (minuto / 100f);
        return horaCerta;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return  "nome='" + nome + '\'' +
                ", horario=" + horaDoFilme() + " h" +
                ", autores='" + autores;
    }
}
