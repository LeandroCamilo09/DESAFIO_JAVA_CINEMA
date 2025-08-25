import models.DataHora;

public class Teste {
    public static void main(String[] args) {
        DataHora hora = new DataHora();

        System.out.println("======= Saldação ======");
        System.out.println("Olá! " + hora.turno());
        System.out.println("=======================");
        System.out.println(hora);
    }
}
