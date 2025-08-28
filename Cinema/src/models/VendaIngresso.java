package models;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VendaIngresso {
    private Cadastro cadastros;
    private List<Filme> filmes;
    private Filme filmeEscolhido;
    private Sala salaDoFilmeEscolhido;
    private Scanner scanner;
    private int qtdIngressos;
    private List cadeirasEscolhidas;
    private double valorDoIngresso;
    private double valorTotal;


    public VendaIngresso() {
    }

    public VendaIngresso(Cadastro cadastros) {
        this.cadastros = cadastros;
        this.filmes = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.cadeirasEscolhidas = new ArrayList<>();
        this.valorDoIngresso = 11.2;
        this.valorTotal = 0.0;
    }

    public void setSalaDoFilmeEscolhido(Sala salaDoFilmeEscolhido) {
        this.salaDoFilmeEscolhido = salaDoFilmeEscolhido;
    }

    public void setFilmeEscolhido(Filme filmeEscolhido) {
        this.filmeEscolhido = filmeEscolhido;
        this.valorTotal = qtdIngressos * valorDoIngresso;
    }

    public void setQtdIngressos(int qtdIngressos) {
        this.qtdIngressos = qtdIngressos;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal += valorTotal;
    }

    public void setFilmes(Filme filme) {
        this.filmes.add(filme);
    }

    public void catalago(){
        for (int i = 0; i <cadastros.getListaDeSalas().size(); i++) {
            for (int j = 0; j <cadastros.getListaDeSalas().get(i).getFilmes().size() ; j++) {
                setFilmes((Filme)cadastros.getListaDeSalas().get(i).getFilmes().get(j));
            }
        }
        for (int i = 0; i < filmes.size() ; i++) {
            System.out.println("["+i+"] " + filmes.get(i));
        }
    }

    public void escolhendoAssentos(){
        System.out.println("==============================");
        System.out.println("Por favor os assentos que lhe agrada.");
        System.out.println("obs: as cadeiras do meio são tem um acrécimo de R$ 2,00.");

        for (int i = 0; i < salaDoFilmeEscolhido.getCadeirasDaSala().size() ; i++) {
            System.out.println(salaDoFilmeEscolhido.getCadeirasDaSala().get(i));
        }
        System.out.println("==============");
        for (int i = 1; i <= qtdIngressos ; i++) {
            System.out.println("Assendo "+i+": ");
            int cadeira = scanner.nextInt();
            scanner.nextLine();
            salaDoFilmeEscolhido.getCadeirasDaSala().get(cadeira-1).setDisponibilidade(false);
            cadeirasEscolhidas.add(cadeira);
            setValorTotal(valorDoIngresso);
            if(salaDoFilmeEscolhido.getCadeirasDaSala().get(cadeira-1).getPosicao().getPosicao() == "Meio"){
                setValorTotal(2.0);
            }
        }

        System.out.println("========= Cadeiras escolhidas com sucesso! =========");
    }

    public void descobrirSala(int idFilme){
        setFilmeEscolhido(filmes.get(idFilme));

        for (int i = 0; i <cadastros.getListaDeSalas().size() ; i++) {
            for (int j = 0; j <cadastros.getListaDeSalas().get(i).getFilmes().size() ; j++) {
                if (cadastros.getListaDeSalas().get(i).getFilmes().get(j) == filmes.get(idFilme)){
                    setSalaDoFilmeEscolhido(cadastros.getListaDeSalas().get(i));
                    System.out.println();
                    break;
                }
            }
        }
    }

    public void listaDeCadeiras(){
        System.out.println("========== Sala "+ salaDoFilmeEscolhido.getNumeroDaSala() + " | Cadeiras disponíveis ==========");
        for (int i = 0; i < salaDoFilmeEscolhido.getCadeirasDaSala().size(); i++) {
            System.out.println(salaDoFilmeEscolhido.getCadeirasDaSala().get(i));
        }
    }

    public void recibo(){
        DataHora data = new DataHora();
        String dataDoRecibo = data.getDataHoraFormatada();
        System.out.println("===================");
        System.out.println("       RECIBO\n");
        System.out.println("Data: " + dataDoRecibo);
        System.out.println("Sala: " + salaDoFilmeEscolhido.getNumeroDaSala());
        System.out.println("Filme: " + filmeEscolhido);
        System.out.println("Assentos: " + cadeirasEscolhidas);
        System.out.println("Total a pagar R$: " + valorTotal+"\n");
        System.out.println("===================");
    }


    public void vend(){
        System.out.println("==============================");
        System.out.println("Cinema CINE-CAMILO | INGRESSOS");
        System.out.println("========== CATÁLAGO ==========");
        catalago();
        System.out.println("Escolha um dos filmes do nosso catálago, \ndigitando o nº correspondente:");
        int resposta = scanner.nextInt();
        scanner.nextLine();
        descobrirSala(resposta);

        System.out.println("==============================");
        System.out.println(
                "Quantos ingressos deseja comprar? (1 und R$ 11,20)" +
                "\nResposta:");
        int respostaQtd = scanner.nextInt();
        setQtdIngressos(respostaQtd);
        listaDeCadeiras();
        escolhendoAssentos();
        recibo();
        System.out.println("____ BOM FILME! ____");











    }
}
