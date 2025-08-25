package models;

import java.time.LocalDateTime;

public class DataHora {
    private LocalDateTime agora;
    private int hora;
    private int minuto;

    public DataHora() {
        this.agora = LocalDateTime.now();
        this.hora = agora.getHour();
        this.minuto = agora.getMinute();
    }

    public LocalDateTime getAgora() {
        return agora;
    }

    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public float pegandoHoraAtual(){
        float horaAtual = hora + (minuto/100f);
        return horaAtual;
    }

    public String turno(){
        float horaAtual = pegandoHoraAtual();
        if(horaAtual > 0.00 && horaAtual< 12.00){
            return "Bom dia";
        } else if (horaAtual >= 12.00 && horaAtual< 17.59) {
            return "Boa tarde";
        }else{
            return "Boa noite";
        }
    }

    @Override
    public String toString() {
        return "DataHora{" +
                "horaMinuto=" + pegandoHoraAtual() +
                ", hora=" + hora +
                ", minuto=" + minuto +
                '}';
    }
}
