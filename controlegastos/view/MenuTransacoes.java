package controlegastos.view;

import controlegastos.app.Gerenciador;
import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.ControleGastosException;
import controlegastos.modelo.Categoria;
import controlegastos.modelo.Conta;
import controlegastos.modelo.Transacao;
import controlegastos.servico.Leitor;
import controlegastos.servico.Menu;
import controlegastos.servico.Validador;
import java.math.BigDecimal;
import java.util.Scanner;

public class MenuTransacoes implements Menu{

    private int opcaoSelecionada;
    private Scanner s;
    private Gerenciador g;

    public MenuTransacoes(Gerenciador g, Scanner s){

        this.g=g;
        this.s=s;

    }

    // Polimorfismo de sobrescrita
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

    // Polimorfismo de sobrescrita
    @Override 
    public void menu() {
        do {
            imprimir();

            opcaoSelecionada = Leitor.ler(
                    "Escolha uma opção:",
                    s,
                    Validador::validarOpcao);

            switch (opcaoSelecionada) {

                case 1:
                    criarTransacao();
                    break;

                case 2:
                    g.listarTransacoes();
                    break;

                case 3:
                    editarTransacao();
                    break;

                case 4:
                    removerTransacao();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Digite uma opção válida!");
                    break;

            }

        } while (opcaoSelecionada != 5);

    }
    
    private void criarTransacao() {
        try {
            g.listarContas();
            int id = Leitor.ler("Digite o id da conta:", s, Validador::validarOpcao);

            Conta c = g.buscarPorConta(id);

            if (c == null) {
                throw new IllegalArgumentException("Conta com ID " + id + " não encontrada");
            }

            String nome = Leitor.ler("Qual é o nome da transação:", s, Validador::validarNome);
            String descricao = Leitor.ler("Qual é a descrição da transação:", s,
                    Validador::validarDescricao);

            g.listarCategorias();

            Categoria categoria = Leitor.ler("Qual é a categoria da transação:", s,
                    Validador::validarCategoria);

            BigDecimal valor = Leitor.ler("Qual o valor da transação: ", s, Validador::validarValor);

            g.registrarTransacao(c, nome, descricao, categoria.getTipoDeCategoria(), categoria, valor);
            System.out.println("Transação criada com sucesso!");

        } catch(ControleGastosException | IllegalArgumentException e){
            System.out.println(e.getMessage());
        }catch (Exception e) {
            System.out.println("Erro inesperado :" + e.getMessage());
        }
    }

    private void editarTransacao() {
        try {
            g.listarTransacoes();

            int id = Leitor.ler("Qual o ID da transação que deseja alterar: ", s,
                    Validador::validarOpcao);

            Transacao t = g.buscarTransacaoPorID(id);

            if (t == null) {
                throw new IllegalArgumentException("Transação com ID " + id + " não encontrada");
            }

            int edicaoOpcao = Leitor.ler(
                    "O que deseja alterar?\n1 - Nome\n2 - Descrição\n3 - Categoria\n4 - Valor\n", s,
                    Validador::validarOpcao);

            switch (edicaoOpcao) {
                case 1 -> {
                    String nome = Leitor.ler("Digite o novo nome: ", s, Validador::validarNome);
                    g.editarNomeTransacao(t, nome);
                }

                case 2 -> {
                    String desc = Leitor.ler("Digite a nova descrição: ", s, Validador::validarDescricao);
                    g.editarDescricaoTransacao(t, desc);
                }

                case 3 -> {
                    g.listarCategorias(t.getTipoDeCategoria());
                    Categoria categoria = Leitor.ler("Escolha a nova categoria: ", s,
                            Validador::validarCategoria);
                    if (categoria.getTipoDeCategoria() != t.getTipoDeCategoria()) {
                        throw new CategoriaNaoDefinidaException(
                                "Não pode escolher uma categoria de outro tipo");
                    }
                    g.editarCategoriaTransacao(t, categoria);
                }
                case 4 -> {
                    BigDecimal valor = Leitor.ler("Digite o novo valor:", s, Validador::validarValor);
                    Conta c = g.buscarContaPorTransacao(t);
                    c.atualizarValorTransacao(t, valor);
                }

                default -> {
                    throw new IllegalArgumentException("Digite uma opção válida!");
                }
            }
            System.out.println("Transação alterada com sucesso!\n");

        } catch(ControleGastosException | IllegalArgumentException e){
            System.out.println(e.getMessage());
        }catch (Exception e) {
            System.out.println("Erro inesperado :" + e.getMessage());
        }
    }

    private void removerTransacao() {
        try {
            g.listarTransacoes();
            int idTransacao = Leitor.ler("Qual o ID da transação deseja remover: ", s, Validador::validarOpcao);

            Transacao t = g.buscarTransacaoPorID(idTransacao);

            if (t == null) {
                throw new IllegalArgumentException("Transação com ID " + idTransacao + " não encontrada");
            }

            Conta c = g.buscarContaPorTransacao(t);

            c.removerTransacao(t);
            g.removerTransacao(t);
            System.out.println("Transação removida com sucesso!\n");
        } catch(ControleGastosException | IllegalArgumentException e){
            System.out.println(e.getMessage());
        }catch (Exception e) {
            System.out.println("Erro inesperado :" + e.getMessage());
        }
    }

}
