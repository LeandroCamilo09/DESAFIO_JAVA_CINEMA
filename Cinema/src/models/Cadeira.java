package models;

public class Cadeira {
    private int numeroDaCadeira;
    private boolean disponibilidade;
    private Posicao posicao;

    public Cadeira() {
    }

    public Cadeira(int numeroDaCadeira) {
        this.numeroDaCadeira = numeroDaCadeira;
        this.disponibilidade = false;
        this.posicao = obterPosicao();
    }

    public int getNumeroDaCadeira() {
        return numeroDaCadeira;
    }

    public boolean isDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    public Posicao getPosicao() {
        return posicao;
    }

    public Posicao obterPosicao(){
        if(numeroDaCadeira <11){
            return Posicao.FRENTE;
        }else if(numeroDaCadeira >10 && numeroDaCadeira<31){
            return Posicao.MEIO;
        }else{
            return Posicao.FUNDO;
        }
    }



    @Override
    public String toString() {
        return "Cadeira Nº: "+ numeroDaCadeira +
                "\n- Posição: "+ posicao.getPosicao() +
                "\n-Disponibilidade: " + disponibilidade;

    }
}
