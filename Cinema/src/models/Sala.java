package models;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private int numeroDaSala;
    private List<Filme>filmes;
    private List<Cadeira>cadeirasDaSala;

    public Sala() {
    }

    public Sala(int numeroDaSala) {
        this.numeroDaSala = numeroDaSala;
        this.filmes = new ArrayList<>();
        this.cadeirasDaSala = new ArrayList<>();
        setCadeirasDaSala();
    }

    public int getNumeroDaSala() {
        return numeroDaSala;
    }

    public List<Cadeira> getCadeirasDaSala() {
        return cadeirasDaSala;
    }

    public void setCadeirasDaSala() {
        for (int i = 0; i <30 ; i++) {
            this.cadeirasDaSala.add(new Cadeira(i+1));
        }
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
