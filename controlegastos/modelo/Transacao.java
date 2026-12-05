package controlegastos.modelo;

import controlegastos.servico.Validador;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Transacao {

    // Contador Global dos IDs das Transações
    private static int IDs = 1;

    private final int ID;
    private String nome;
    private String descricao;
    private TipoDeCategoria tipoDeCategoria;
    private Categoria categoria;
    private BigDecimal valor;
    private LocalDate data;

    protected Transacao (String nome, String descricao, TipoDeCategoria tipoDeCategoria, Categoria categoria, BigDecimal valor) {
        this.nome = Validador.validarNome(nome);
        this.descricao = Validador.validarDescricao(descricao);
        this.tipoDeCategoria = tipoDeCategoria;
        this.categoria = Validador.validarCategoria(categoria, tipoDeCategoria);
        this.valor = Validador.validarValor(valor);
        this.data = LocalDate.now();
        this.ID = IDs++;
    }

    public abstract BigDecimal efeitoNoSaldo();

    public int getID() {
        return ID;
    }
    public String getNome() {
        return nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public TipoDeCategoria getTipoDeCategoria() {
        return tipoDeCategoria;
    }
    public Categoria getCategoria() {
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
    public void alterarCategoria(Categoria categoria) {
        this.categoria = Validador.validarCategoria(categoria, getTipoDeCategoria());
    }
    public void alterarValor(BigDecimal valor) {
        this.valor = Validador.validarValor(valor);
    }
}
