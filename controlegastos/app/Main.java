package controlegastos.app;

import controlegastos.modelo.Conta;
import controlegastos.modelo.Despesa;
import controlegastos.modelo.Receita;
import controlegastos.modelo.Titular;
import controlegastos.modelo.Transacao;

public class Main {
    public static void main(String[] args) {

        Conta c1 = new Conta(new Titular("Gabriel", "35293595225"));

        Transacao t1 = new Receita("Empresa Alfa Ltda.", "NULL", "3500.00", "Salários");
        Transacao t2 = new Despesa("Companhia  de Energia", "NULL", "180.50", "Luz");
        Transacao t3 = new Despesa("Supermercado Bom Preço", "NULL", "650.00", "Alimentação");
        Transacao t4 = new Receita("João Silva (cliente)", "NULL", "800.00", "Honorários");
        Transacao t5 = new Despesa("Operadora Conecta", "NULL", "119.90", "Comunicações");

        System.out.println("A");
        c1.adicionarTransacao(t1);
        System.out.println(c1.getSaldo());
        System.out.println("B");
        c1.adicionarTransacao(t2);
        System.out.println(c1.getSaldo());
        System.out.println("C");
        c1.adicionarTransacao(t3);
        System.out.println(c1.getSaldo());
        System.out.println("D");
        c1.adicionarTransacao(t4);
        System.out.println(c1.getSaldo());
        System.out.println("E");
        System.out.println(c1.getSaldo());
        c1.adicionarTransacao(t5);
        System.out.println(c1.getSaldo());


    }
}