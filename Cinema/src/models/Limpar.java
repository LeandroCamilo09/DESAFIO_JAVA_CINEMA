package models;

public class Limpar {
    public void limpar(){
        try {
            String os = System.getProperty("os.name");

            if (os.contains("Windows"))
            {
                Runtime.getRuntime().exec("cls");
            }
            else
            {
                Runtime.getRuntime().exec("clear");
            }
        }catch (final Exception e){
            System.out.println("Deu erro, te vira!");
        }
    }
}
