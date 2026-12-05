package controlegastos.app;

import controlegastos.modelo.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.function.IntSupplier;

public class Gerenciador {

    private final HashMap<Integer, Conta> contas;
    private final List<Transacao> transacoes;

    public Gerenciador() {
        this.contas = new HashMap<>();
        this.transacoes = new ArrayList<>();
    }

    public void criarConta(String cpf, String nome) {
        Conta conta = new Conta(new Titular(nome, cpf));
        contas.put(conta.getCodigo(), conta);
    }

    public Conta buscarPorConta (int ID) {
        return contas.get(ID);
    }

    public Transacao buscarTransacaoPorID(int idTransacao) {
        for (Conta conta : contas.values()) {
            Transacao transacao = conta.buscarTransacaoPorID(idTransacao);
            if (transacao != null) {
                return transacao;
            }
        }
        return null;
    }
    
    public Conta buscarContaPorTransacao(Transacao t) {
        for (Conta conta : contas.values()) {
            Transacao transacao = conta.buscarTransacaoPorID(t.getID());
            if (transacao != null) {
                return conta;
            }
        }
        return null;
    }

    private Transacao criarTransacao (String nome, String descricao, TipoDeCategoria tipoDeCategoria, Categoria categoria, BigDecimal valor) {
        if (tipoDeCategoria == null) {
            throw new IllegalArgumentException("O tipo de categoria não pode ser nulo");
        }
        return switch (tipoDeCategoria) {
            case RECEITA -> new Receita(nome, descricao, categoria, valor);
            case DESPESA -> new Despesa(nome, descricao, categoria, valor);
        };
    }

    public void registrarTransacao(Conta conta, String nome, String descricao, TipoDeCategoria tipoDeCategoria,
            Categoria categoria, BigDecimal valor) {
        Objects.requireNonNull(conta, "A referência para conta é nula!");
        Transacao transacao = criarTransacao(nome, descricao, tipoDeCategoria, categoria, valor);
        conta.adicionarTransacao(transacao);
        transacoes.add(transacao);
    }

    public void removerTransacao(Transacao t) {
        this.transacoes.remove(t);
    }
    
    public void editarNomeTransacao(Transacao t, String novoNome) {
        t.alterarNome(novoNome);
    }

    public void editarDescricaoTransacao(Transacao t, String novaDescricao) {
        t.alterarDescricao(novaDescricao);
    }
    
    public void editarCategoriaTransacao(Transacao t, Categoria c) {
        t.alterarCategoria(c);
    }

    public void exibirExtrato(int idConta) {
        Conta conta = buscarPorConta(idConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta com ID " + idConta + " não encontrada");
        }

        conta.imprimirExtrato();
    }

    public void listarContas() {
        System.out.println("\n================ CONTAS =================");
        for (Conta conta : contas.values()) {
            System.out.println("ID: " + conta.getCodigo() + " - Titular: " + conta.getTitular().getNome());
        }
        System.out.println();
    }

    public void listarCategorias() {
        System.out.println("\n============ CATEGORIAS ===========");
        for (Categoria cat : Categoria.values()) {
            System.out.println(cat.getID() + " - " + cat);
        }
    }

    public void listarCategorias(TipoDeCategoria tipo) {
        System.out.println("\n============ CATEGORIAS ===========");
        for (Categoria cat : Categoria.values()) {
            if(cat.getTipoDeCategoria() == tipo) System.out.println(cat.getID() + " - " + cat);
        }
    }
    
    public void listarTransacoes() {
        System.out.println("\n============ TRANSAÇÕES ===========");
        exibirLinha(new String[]{"ID", "CATEGORIA", "NOME", "VALOR"});

        for (Transacao t : transacoes) {
            exibirLinha(new String[] { String.valueOf(t.getID()), t.getCategoria().toString(), t.getNome(),
                    "R$" + t.efeitoNoSaldo().toPlainString() });
        }
    }
    
    public int maiorID() {
        int maior = 1;
        for (Transacao t : transacoes) {
            if (String.valueOf(t.getID()).length() > maior)
                maior = String.valueOf(t.getID()).length();
        }
        return maior;
    }

    public int maiorNome() {
        int maior = 1;
        for (Transacao t : transacoes) {
            if (t.getNome().length() > maior)
                maior = t.getNome().length();
        }
        return maior;
    }

    public int maiorCategoria() {
        int maior = 1;
        for (Transacao t : transacoes) {
            if (t.getCategoria().toString().length() > maior)
                maior = t.getCategoria().toString().length();
        }
        return maior;
    }

    public int maiorValor() {
        int maior = 1;
        for (Transacao t : transacoes) {
            if (t.efeitoNoSaldo().toPlainString().length() > maior)
                maior = t.efeitoNoSaldo().toPlainString().length();
        }
        return maior;
    }

    public void exibirEspaco(IntSupplier f, int inicial) {
        int limite = f.getAsInt() + 4;

        if(inicial >= limite) limite = inicial + 1; 
        for (int i = inicial; i < limite; i++) {
            System.out.print(" ");
        }
    }
    
    public void exibirLinha(String[] strings) {
        //Exibir ID
        System.out.print(strings[0]);
        exibirEspaco(this::maiorID, strings[0].length());

        //Exibir Categoria
        System.out.print(strings[1]);
        exibirEspaco(this::maiorCategoria, strings[1].length());

        //Exibir Nome
        System.out.print(strings[2]);
        exibirEspaco(this::maiorNome, strings[2].length());

        //Exibir Valor
        exibirEspaco(this::maiorValor, strings[3].length());
        if (strings[3].contains("-")){
            System.out.print("-"+"R$"+strings[3].replace("-", "").replace(".",","));
        }else{
            System.out.print(strings[3].replace(".",","));
        }

        System.out.println();
    }
}
