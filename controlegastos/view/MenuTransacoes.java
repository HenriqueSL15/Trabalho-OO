package controlegastos.view;

import controlegastos.app.Gerenciador;
import controlegastos.modelo.Transacao;
import controlegastos.servico.Leitor;
import controlegastos.servico.Menu;

import java.util.List;
import java.util.Scanner;

public class MenuTransacoes implements Menu{

    private int opcaoSelecionada;
    private Scanner s;
    private Gerenciador g;
    private List<Transacao> transacoes;

    public MenuTransacoes(Gerenciador g, Scanner s){

        this.g=g;
        this.s=s;

    }

    @Override 
    public void imprimir(){

        System.out.println("\n===== MENU DE TRANSAÇÕES =====");
        System.out.println("1 - Cadastrar transação");
        System.out.println("2 - Listar transações");
        System.out.println("3 - Editar transação");
        System.out.println("4 - Remover transação");
        System.out.println("5 - Voltar");
        System.out.println("==============================");

    }

    @Override 
    public void menu(){

        do{
            imprimir();

            opcaoSelecionada=Leito.ler(
                "Escolha uma opção:",
                s,
                Integer::parseInt
            );

            switch(opcaoSelecionada){

                case 1:
                    System.out.println("Cadastro de transação.");
                    break;

                case 2:
                    System.out.println("Edição de transação.");
                    break;

                case 3:
                    System.out.println("Remoção de transação.");
                    break;

                case 4:
                    System.out.println("Voltando ao menu principal...");
                    break;

                default:
                    System.out.println("Digite uma opção válida!");
                    break;

            }

        }while(opcaoSelecionada !=4);
        
    }

}
