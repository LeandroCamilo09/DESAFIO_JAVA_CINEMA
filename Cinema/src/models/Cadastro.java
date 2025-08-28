package models;

import java.time.LocalTime;
import java.util.*;

public class Cadastro {
    private Scanner scanner;
    private List<Sala> listaDeSalas = new ArrayList<>();

    public Cadastro() {
        this.scanner = new Scanner(System.in);
    }

    public List<Sala> getListaDeSalas() {
        return listaDeSalas;
    }

    public void setListaDeSalas(Sala salas) {
        this.listaDeSalas.add(salas);
    }

    public void adicionandoFilmes(Sala sala, int i){
        while (true){
            System.out.println("Digite o nome do filme: ");
            String nomeDoFilme = erroEntradaString(scanner);

            System.out.println("Qual o horário do filme: ");
            LocalTime horarioDoFilme = LocalTime.parse(erroEntradaHora(scanner));

            System.out.println("Quais os atores do filme: ");
            String autoresDoFilme = erroEntradaString(scanner);
            Filme filme = new Filme(nomeDoFilme, horarioDoFilme, autoresDoFilme);
            sala.adicionarFilme(filme);


            System.out.println("Deseja adicionar mais um filme na sala ("+i+")?\n[1] SIM\n[2] NÃO\n Resposta: ");
            int resposta = erroEntradaInt(scanner);
            scanner.nextLine();

            if(resposta == 1){
                System.out.println("===== Adicionando novo filme =====\n");
            } else if (resposta == 2) {
                System.out.println("Cadastro de filmes da sala ("+ i +") finalizado");
                System.out.println("==================\n");
                break;
            }else{
                System.out.println("==========================================================");
                System.out.println("Por favor digite um número correspondente ao que deseja.");
                System.out.println("Deseja adicionar mais um filme na sala ("+i+")?\n[1] SIM\n[2] NÃO\n Resposta: ");
                System.out.println("==========================================================");
                resposta= erroEntradaInt(scanner);
                scanner.nextLine();
            }
        }
    }

    public void encerrarPrograma(){
        System.out.println("===================================");
        System.out.println("Operação concluida - até a próxima");
        System.out.println("===================================");
        scanner.nextLine();
    }

    public static int erroEntradaInt(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("ERRO | Digite um número, por favor:");
                scanner.nextLine();
            }

        }
    }

    public String erroEntradaString(Scanner scanner){
        while (true){
            try {
                return scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("ERRO | Digite a hora do filme, por favor:");
                scanner.nextLine();
            }
        }
    }

    public String erroEntradaHora(Scanner scanner){
        String entrada = scanner.nextLine();
        while (true){
            String[] horario = entrada.split(":");
            if(entrada.length() == 5 && Integer.parseInt(horario[0]) < 24 && Integer.parseInt(horario[1]) <= 59){
                break;
            } else {
                System.out.println("Por favor digite um horário válido, no formato HH:mm: ");
                entrada = scanner.nextLine();
            }

        }
        return entrada;
    }

    public void menu(){
        while (true){
            try {

                System.out.println("=== menu ===");
                System.out.println("O que deseja?");
                System.out.println("[1] Adicionar filme.\n[2] Remover filme.\n[3] Adicionar Sala.\n[4] Listar Filmes.\n[5] Encerrar Cadastro.");
                int resposta = erroEntradaInt(scanner);
                scanner.nextLine();

                if (resposta == 1){
                    System.out.println("Em qual sala deseja adicionar um filme?");
                    for (int i = 0; i <= listaDeSalas.size(); i++) {
                        System.out.println("- Sala (" + (i+1) + ")");
                    }
                    int salaEscolhida = erroEntradaInt(scanner);
                    scanner.nextLine();
                    adicionandoFilmes(getListaDeSalas().get(salaEscolhida-1),resposta);
                } else if (resposta==2) {
                    System.out.println("De qual sala deseja remover um filme?");
                    for (int i = 0; i <= listaDeSalas.size(); i++) {
                        System.out.println("- Sala (" + (i+1) + ")");
                    }
                    int salaEscolhidaId = erroEntradaInt(scanner);
                    scanner.nextLine();
                    System.out.println("=== Lista de filme da Sala ("+ salaEscolhidaId+")");
                    Sala salaEscolhida = getListaDeSalas().get(salaEscolhidaId-1);
                    salaEscolhida.listarNomesFilmes();
                    System.out.println("Qua filme deseja remover?: ");
                    int filmeEscolhidoId = erroEntradaInt(scanner);
                    salaEscolhida.deletarFilme(filmeEscolhidoId);
                    System.out.println("Filme "+salaEscolhida.getFilmes().get(filmeEscolhidoId)+" deletado com sucesso!");
                } else if (resposta==3) {
                    System.out.println("=== Criando nova sala de nº "+(listaDeSalas.size()+1)+"===");
                    Sala sala = new Sala((listaDeSalas.size()+1));
                    adicionandoFilmes(sala,(listaDeSalas.size()+1));
                    System.out.println();
                } else if (resposta==4) {
                    System.out.println("===== LISTA DE SALAS ======");
                    if(listaDeSalas.size() == 0){
                        System.out.println("Nenhuma Sala cadastrada até o momento.");
                    }else {
                        System.out.println(getListaDeSalas());
                    }
                    System.out.println("===========================");
                }else if (resposta==5) {
                    encerrarPrograma();
                    break;
                }
            } catch (InputMismatchException e){
                System.out.println("Você forneceu uma informação inesperada, por favor confira sua resposta.");
            }
        }
    }

    public void cadastrar(){

        DataHora hora = new DataHora();
        System.out.println(hora.turno() + " !\n Você quer adicionar quantas salas de cinemas?");
        int quantidadeDeSalas = erroEntradaInt(scanner);

        for (int i = 1; i <= quantidadeDeSalas; i++) {
            System.out.println("Deseja adiconar um filme na sala ["+i+"]?\n[1] sim\n[2] não");
            int resposta = erroEntradaInt(scanner);
            Sala sala = new Sala(i);
            scanner.nextLine();

            if(resposta == 1){
                System.out.println("=== Sala " + i + " ===");
                adicionandoFilmes(sala,i);
            } else if (resposta == 2) {
                System.out.println("Cadastro da sala ("+ i +") finalizado");
                System.out.println("==================\n");
            }else{
                System.out.println("Por favor digite um número correspondente ao que deseja.");
            }

            setListaDeSalas(sala);
        }

        System.out.println("Deseja encerrar o cadastro de filmes?\n[1] SIM\n[2] NÃO\n Resposta:");
        int resposta = erroEntradaInt(scanner);

        if(resposta==1){
            System.out.println("CADASTRO CONCLÍDO.");
            System.out.println(getListaDeSalas());
            encerrarPrograma();
        }else if (resposta==2) {
            menu();
        }
    }


    @Override
    public String toString() {
        return "Cadastro{" +
                ", listaDeSalas=" + listaDeSalas +
                '}';
    }
}
