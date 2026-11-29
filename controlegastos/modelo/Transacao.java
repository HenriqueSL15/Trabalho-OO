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
    private Categoria categoria;
    private BigDecimal valor;
    private LocalDate data;
    private TipoDeCategoria tipoDeCategoria;

    public Transacao (String nome, String descricao, Categoria categoria, BigDecimal valor, TipoDeCategoria tipoDeCategoria) {
        this.ID = IDs++;
        this.nome = Validador.validarNome(nome);
        this.descricao = Validador.validarDescricao(descricao);
        this.categoria = Validador.validarCategoria(categoria, tipoDeCategoria);
        this.valor = Validador.validarValor(valor);
        this.tipoDeCategoria = tipoDeCategoria;
        this.data = LocalDate.now();
    }

    abstract BigDecimal efeitoNoSaldo();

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
    public Categoria getCategoria() {
        return categoria;
    }
    public BigDecimal getValor() {
        return valor;
    }
    public LocalDate getData() {
        return data;
    }
    public TipoDeCategoria getTipoDeCategoria() {
        return tipoDeCategoria;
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

    public enum TipoDeCategoria {
        RECEITA,
        DESPESA,
    }

    public enum Categoria {

        Salarios(TipoDeCategoria.RECEITA),
        Honorarios(TipoDeCategoria.RECEITA),
        Rendimentos(TipoDeCategoria.RECEITA),
        Moradia(TipoDeCategoria.DESPESA),
        Luz(TipoDeCategoria.DESPESA),
        Agua(TipoDeCategoria.DESPESA),
        Comunicacoes(TipoDeCategoria.DESPESA),
        Alimentacao(TipoDeCategoria.DESPESA),
        Transporte(TipoDeCategoria.DESPESA),
        Saude(TipoDeCategoria.DESPESA),
        Educacao(TipoDeCategoria.DESPESA),
        Lazer(TipoDeCategoria.DESPESA);

        private final TipoDeCategoria tipoDeCategoria;

        Categoria(TipoDeCategoria tipoDeCategoria) {
            this.tipoDeCategoria = tipoDeCategoria;
        }

        public TipoDeCategoria getTipoDeCategoria() {
            return tipoDeCategoria;
        }
    }
}
