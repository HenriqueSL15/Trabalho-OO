package controlegastos.view;

import controlegastos.app.Gerenciador;
import controlegastos.excecoes.CPFInvalidoException;
import controlegastos.excecoes.ControleGastosException;
import controlegastos.modelo.Titular;
import controlegastos.servico.Leitor;
import controlegastos.servico.Menu;
import controlegastos.servico.Validador;
import java.util.Scanner;

public class MenuPrincipal implements Menu{

    private int opcaoSelecionada;
    private Scanner s;
    private Gerenciador g;

    public MenuPrincipal(Scanner s) {
        this.s = s;
        this.g = new Gerenciador();
    }
    
    // Polimorfismo de sobrescrita
    @Override 
    public void imprimir() {
        System.out.println("\nO que deseja fazer?\r\n"
                + "1 - Criar uma conta/titular\r\n"
                + "2 - Transação (criar, editar, remover)\r\n"
                + "3 - Imprimir extrato de uma conta\r\n"
                + "4 - Sair");
    }
    
    // Polimorfismo de sobrescrita
    @Override 
    public void menu() {
        imprimir();
        do{
            opcaoSelecionada = Leitor.ler(null, s, Validador::validarOpcao);
            switch(this.opcaoSelecionada) {
				case 1 -> {
                    try{
                        String cpf = Leitor.ler("Digite o CPF: ", s, Validador::validarCPF);
                        Titular t = g.buscarTitular(cpf);

                        if(t != null){
                            throw new CPFInvalidoException("Já existe uma conta com esse cpf!");
                        }

                        String nome = Leitor.ler("Digite o nome: ", s, Validador::validarNome);
                        g.criarConta(cpf, nome);
                        System.out.println("Conta criada com sucesso!");
                    }catch(ControleGastosException e){
                        System.out.println(e.getMessage());
                    }catch(Exception e){
                        System.out.println("Erro inesperado: " + e.getMessage());
                    }
                    imprimir();
                    
                }
				case 2 -> {
                    // Polimorfismo por inclusão
                    Menu mt = new MenuTransacoes(g, s);
                    mt.menu();
                    imprimir();
                    break;
                }
				case 3 -> {
                    exibirExtrato();
                    imprimir();
                }
				case 4 -> System.out.println("Saindo...");
				default -> System.out.println("Digite uma opção válida!");

			}
        } while (opcaoSelecionada != 4);
    }

    private void exibirExtrato() {
        g.listarContas();
        int idConta = Leitor.ler("Digite o ID da conta: ", s, Validador::validarOpcao);
        try {
            g.exibirExtrato(idConta);
        } catch (ControleGastosException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println("Erro inesperado: "+e.getMessage());
        }
    }
}
