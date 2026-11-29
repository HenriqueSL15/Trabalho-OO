package controlegastos.servico;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.DescricaoInvalidaOuNulaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import controlegastos.modelo.Transacao;

import java.math.BigDecimal;

public class Validador {


    public static String validarNome (String nome) {
        if (nome == null) {
            throw new NomeInvalidoOuNuloException("O nome de uma transação não pode ser nulo");
        }
        if (nome.isEmpty()) {
            throw new NomeInvalidoOuNuloException("O nome de uma transação não pode ser vazio");
        }

        return nome;
    }

    public static String validarDescricao (String descricao) {
        if (descricao == null) {
            throw new NullPointerException("A descricação de uma transação não pode ser nula");
        }
        if (descricao.isEmpty()) {
            throw new DescricaoInvalidaOuNulaException("A descricação de uma transação não pode ser vazia");
        }

        return descricao;
    }

    public static String validarCPF(String cpf){
        if (!cpf.matches("^\\d{11}$")) {
            throw new ValorInvalidoException("O CPF deve conter exatamente 11 números, sem pontos ou traços.");
        }

        return cpf;
    }

    public static Transacao.Categoria validarCategoria (Transacao.Categoria categoria, Transacao.TipoDeCategoria tipoDeCategoria) {
        if (categoria == null) {
            throw new CategoriaNaoDefinidaException("A categoria da transação não pode ser nula");
        }
        if (!categoria.getTipoDeCategoria().equals(tipoDeCategoria)) {
            throw new CategoriaNaoDefinidaException("A categória atribuída é de tipo incompatível");
        }

        return categoria;
    }

    public static BigDecimal validarValor (BigDecimal valor) {
        if (valor == null) {
            throw new NullPointerException("O valor de uma transação deve ser não nulo");
        }
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValorInvalidoException("O valor da transação deve ser um número maior do que zero");
        }

        return valor;
    }
}
