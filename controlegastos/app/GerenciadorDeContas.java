package controlegastos.app;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import controlegastos.modelo.Conta;
import controlegastos.modelo.Titular;
import controlegastos.servico.Leitor;

public class GerenciadorDeContas {

    private List<Conta> contas;
    private Scanner sc;

    GerenciadorDeContas(Scanner sc){
        this.sc = sc;
        this.contas = new ArrayList<>();
    }


    void criarConta() {
        String titular = Leitor.ler("Qual é o nome do titular da conta?", sc, entrada -> {
            if(entrada.isEmpty()) {
                throw new NomeInvalidoOuNuloException("Digite um nome!");
            }

            if(entrada.matches("\\d+")) {
                throw new NomeInvalidoOuNuloException("Digite um nome válido!");
            }

            return entrada;
        });

        String cpf = Leitor.ler("Qual é o cpf do titular da conta?", sc, entrada -> {
            if(entrada.length() != 11) {
                throw new ValorInvalidoException("O CPF deve conter exatamente 11 dígitos.");
            }

            if (!entrada.matches("\\d{11}")) {
                throw new ValorInvalidoException("O CPF deve conter exatamente 11 números, sem pontos ou traços.");
            }

            return entrada;
        });

        Conta c = new Conta(new Titular(titular, cpf));
        this.contas.add(c);

        System.out.println("Conta criada com sucesso!");
    }

    public Conta buscarConta (int ID) {
        for (Conta conta : this.contas) {
            if (conta.getCodigo() == ID) {
                return conta;
            }
        }

        return null;
    }
}
