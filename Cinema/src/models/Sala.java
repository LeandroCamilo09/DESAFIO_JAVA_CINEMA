package models;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private int numeroDaSala;
    private List<Filme>filmes = new ArrayList<>();

    public Sala() {
    }

    public Sala(int numeroDaSala) {
        this.numeroDaSala = numeroDaSala;
    }

    public List getFilmes() {
        return filmes;
    }

    public void listarNomesFilmes(){
        for (int i = 0; i <= filmes.size(); i++) {
            System.out.println((i + 1) + " " + filmes.get(i).getNome());
        }
    }

    public void adicionarFilme(Filme filme) {
        filmes.add(filme);
    }


    public void deletarFilme(int id){
        filmes.remove(id);
    }

    @Override
    public String toString() {
        return "\nSala " + numeroDaSala + "\n" +
                "filmes:\n" + getFilmes();
    }
}
