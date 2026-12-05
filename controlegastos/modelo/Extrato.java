package controlegastos.modelo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;

public class Extrato {

    // Polimorfismo por inclusão
    private List<Transacao> transacoes = new ArrayList<>();

    void adicionar (Transacao transacao) {
        if (transacao == null) {
            throw new NullPointerException("O argumento é uma referência nula!");
        }
        transacoes.add(transacao);
    }

    // Polimorfismo de sobrecarga
    BigDecimal remover (int ID) {
        Transacao transacao = buscarPorID(ID);
        remover(transacao);
        return transacao.efeitoNoSaldo();
    }

    // Polimorfismo de sobrecarga
    BigDecimal remover (Transacao transacao) {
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

    public void exibirEspaco(IntSupplier f, double inicial) {
        double limite = f.getAsInt() + 4;

        if(inicial >= limite) limite = inicial + 1; 
        for (double i = inicial; i < limite; i++) {
            System.out.print(" ");
        }
    }
    
    public void exibirLinha(String[] strings) {
        //Exibir ID
        System.out.print(strings[0]);

        // Coerção implícita (mando int onde recebo double)
        exibirEspaco(this::maiorID, strings[0].length());

        //Exibir Tipo da Categoria
        System.out.print(strings[1]);
        exibirEspaco(() -> 7, strings[1].length());

        //Exibir Categoria
        System.out.print(strings[2]);
        exibirEspaco(this::maiorCategoria, strings[2].length());

        //Exibir Nome
        System.out.print(strings[3]);
        exibirEspaco(this::maiorNome, strings[3].length());

        //Exibir Valor
        exibirEspaco(this::maiorValor, strings[4].length());
        if (strings[4].contains("-")){
            System.out.print("-"+"R$"+strings[4].replace("-", ""));
        }else{
            System.out.print(strings[4]);
        }

        System.out.println();
    }

    public void imprimir (Conta c) {
        System.out.println("================== EXTRATO - " + c.getTitular().getNome() + " ==================");

        exibirLinha(new String[]{"ID", "TIPO", "CATEGORIA", "NOME", "VALOR"});
        

        for (Transacao t : transacoes) {
            exibirLinha(new String[] { String.valueOf(t.getID()),t.getTipoDeCategoria().toString() ,t.getCategoria().toString(), t.getNome(),
                   t.efeitoNoSaldo().toPlainString() });
        }
        
        System.out.println("---------------------------------------");
        System.out.println("SALDO FINAL: R$"+ c.getSaldo().toPlainString().replace(".", ","));
    }
}
