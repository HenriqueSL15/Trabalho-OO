package controlegastos.modelo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;

public class Extrato {

    public List<Transacao> transacoes = new ArrayList<>();

    public void adicionar (Transacao transacao) {
        if (transacoes == null) {
            throw new NullPointerException("O argumento é uma referência nula!");
        }
        transacoes.add(transacao);
    }

    public BigDecimal remover (int ID) {
        Transacao transacao = buscarPorID(ID);
        remover(transacao);
        return transacao.efeitoNoSaldo();
    }

    public BigDecimal remover (Transacao transacao) {
        if (transacao == null) {
            throw new NullPointerException("O argumento é uma referência nula!");
        }

        transacoes.remove(transacao);
        return transacao.efeitoNoSaldo();
    }

    public Transacao buscarPorID(int ID) {
        for (Transacao transacao : transacoes) {
            if (transacao.getID() == ID) {
                return transacao;
            }
        }
        return null;
    }

    public int maiorID() {
        int maior = -1;
        for (Transacao t : transacoes) {
            if (String.valueOf(t.getID()).length() > maior)
                maior = String.valueOf(t.getID()).length();
        }

        return maior;
    }

    public int maiorNome() {
        int maior = -1;
        for (Transacao t : transacoes) {
            if (t.getNome().length() > maior)
                maior = t.getNome().length();
        }

        return maior;
    }

    public int maiorCategoria() {
        int maior = -1;
        for (Transacao t : transacoes) {
            if (t.getCategoria().toString().length() > maior)
                maior = t.getCategoria().toString().length();
        }

        return maior;
    }

    public int maiorValor() {
        int maior = -1;
        for (Transacao t : transacoes) {
            if (t.efeitoNoSaldo().toPlainString().length() > maior)
                maior = t.efeitoNoSaldo().toPlainString().length();
        }

        return maior;
    }

    public void exibirEspaco(IntSupplier f, int inicial) {
        for (int i = inicial; i < f.getAsInt() + 4; i++) {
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
        System.out.print(strings[3]);

        System.out.println();
    }

    public void imprimir (Conta c) {
        System.out.println("================== EXTRATO - " + c.getTitular().getNome() + " ==================");

        exibirLinha(new String[]{"ID", "CATEGORIA", "NOME", "VALOR"});
        

        for (Transacao t : transacoes) {
            exibirLinha(new String[] { String.valueOf(t.getID()), t.getCategoria().toString(), t.getNome(),
                   "R$" +  t.efeitoNoSaldo().toPlainString() });
        }
        
        System.out.println("---------------------------------------");
        System.out.println("SALDO FINAL: R$"+ c.getSaldo().toPlainString().replace(".", ","));
    }
}
