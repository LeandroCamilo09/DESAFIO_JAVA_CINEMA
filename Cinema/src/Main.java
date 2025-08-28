import models.Cadastro;
import models.VendaIngresso;

public class Main {
    public static void main(String[] args) {
        Cadastro cadastro = new Cadastro();
        VendaIngresso ingresso = new VendaIngresso(cadastro);
        cadastro.cadastrar();
        ingresso.vend();

    }
}