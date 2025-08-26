package models;

public enum Posicao {
    FRENTE("Frente"),
    MEIO("Meio"),
    FUNDO("Fundo");

    private String posicao;

    Posicao(String posicao) {
        this.posicao = posicao;
    }

    public String getPosicao() {
        return posicao;
    }
}
