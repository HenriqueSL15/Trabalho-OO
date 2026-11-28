package controlegastos.modelo;

import controlegastos.excecoes.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public abstract class Transacao {

    // Contador Global dos IDs das Transações
    private static int IDs = 1;

    private final int ID;
    private String nome;
    private String descricao;
    private String categoria;
    private BigDecimal valor;
    private LocalDate data;

    public Transacao (String nome, String descricao, BigDecimal valor, String categoria) {
        this.ID = IDs++;
        this.nome = Validador.validarNome(nome);
        this.descricao = Validador.validarDescricao(descricao);
        this.categoria = Validador.validarCategoria(categoria);
        this.valor = Validador.validarValor(valor);
        this.data = LocalDate.now();
    }

    // GETTERS
    public static int getIDs() {
        return IDs;
    }
    public int getID() {
        return ID;
    }
    public String getNome() {
        return nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public String getCategoria() {
        return categoria;
    }
    public BigDecimal getValor() {
        return valor;
    }
    public LocalDate getData() {
        return data;
    }

    public void alterarNome(String nome) {
        this.nome = Validador.validarNome(nome);
    }
    public void alterarDescricao(String descricao) {
        this.descricao = Validador.validarDescricao(descricao);
    }
    public void alterarCategoria(String categoria) {
        this.categoria = Validador.validarCategoria(categoria);
    }
    public void alterarValor(BigDecimal valor) {
        this.valor = Validador.validarValor(valor);
    }

    private static class Validador {

        static String validarNome (String nome) {
            if (nome == null) {
                throw new NullPointerException("O nome de uma transação não pode ser nulo");
            }
            if (nome.isEmpty()) {
                throw new NomeInvalidoException("O nome de uma transação não pode ser vazio");
            }

            return nome;
        }

        static String validarDescricao (String descricao) {
            if (descricao == null) {
                throw new NullPointerException("A descricação de uma transação não pode ser nula");
            }
            if (descricao.isEmpty()) {
                throw new DescricaoInvalidaOuNulaException("A descricação de uma transação não pode ser nula");
            }

            return descricao;
        }

        static String validarCategoria (String categoria) {
            if (categoria == null) {
                throw new CategoriaNaoDefinidaException("");
            }
            if (categoria.isEmpty()) {
                throw new CategoriaNaoDefinidaException("");
            }

            return categoria;
        }

        static BigDecimal validarValor (BigDecimal valor) {
            if (valor.doubleValue() == 0) {
                throw new ValorInvalidoException("O valor de uma transação não pode ser zero");
            }
            if (valor.doubleValue() < 0) {
                throw new ValorInvalidoException("O valor de uma transação não pode ser menor do que zero");
            }

            return valor;
        }
    }
}
