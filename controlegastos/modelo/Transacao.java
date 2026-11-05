package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoException;
import controlegastos.excecoes.SaldoInsuficienteException;
import controlegastos.excecoes.ValorInvalidoException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public abstract class Transacao {

    // Contador Global dos IDs das Transações
    private static int IDs = 0;

    private final int ID;
    private String nome;
    private String descricao;
    private BigDecimal valor;
    private LocalDate data;
    private String categoria;

    protected Transacao (String nome, String descricao, String valor, String categoria) {
        this.nome = nome;
        this.descricao = descricao;
        this.valor = new BigDecimal(valor).setScale(2, RoundingMode.HALF_EVEN);
        this.categoria = categoria;
        this.data = LocalDate.now();
        this.ID = IDs++;
    }

    public abstract boolean planoDeContas(String categoria);

    // FUNÇÕES VALIDADORAS DE ENTRADA
    public boolean validarValor (BigDecimal valor) {
        return valor.compareTo(BigDecimal.ZERO) < 0;
    }

    public boolean validarNome (String nome) {
        return nome == null || nome.isBlank();
    }

    public boolean validarCategoria (String categoria) {
        return categoria.isBlank() || !this.planoDeContas(categoria);
    }

    public boolean validarSaldo (BigDecimal saldo) {
        return this.valor.compareTo(saldo) < 0;
    }

    public void validarTransacao() {
        try {

            if (validarValor(this.getValor()))
                throw new ValorInvalidoException();
            if (validarNome(this.getNome()))
                throw new NomeInvalidoException();
            if (validarCategoria(this.getCategoria()))
                throw new CategoriaNaoDefinidaException();
            if (this instanceof Despesa && validarSaldo(this.getValor()))
                throw new SaldoInsuficienteException();

        } catch (CategoriaNaoDefinidaException |
                 NomeInvalidoException |
                 SaldoInsuficienteException |
                 ValorInvalidoException e) {
            System.out.println(e.getMessage());
        }
    }

    // GETTERS
    public int getID () {
        return ID;
    }
    public String getNome () {
        return nome;
    }
    public String getDescricao () {
        return descricao;
    }
    public BigDecimal getValor () {
        return this.valor;
    }
    public LocalDate getData () {
        return data;
    }
    public String getCategoria () {
        return categoria;
    }
    public String getTipo () {
        return this.getClass().getSimpleName().toUpperCase();
    }


    // SETTERS
    public void setNome (String nome) {
        this.nome = nome;
    }
    public void setDescricao (String descricao) {
        this.descricao = descricao;
    }
    public void setValor (BigDecimal valor) {
        this.valor = valor;
    }
    public void setCategoria (String categoria) {
        this.categoria = categoria;
    }
}
