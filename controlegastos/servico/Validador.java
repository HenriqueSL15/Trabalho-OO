package controlegastos.servico;

import controlegastos.excecoes.CPFInvalidoException;
import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.DescricaoInvalidaOuNulaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import controlegastos.modelo.Categoria;
import controlegastos.modelo.TipoDeCategoria;
import controlegastos.modelo.Titular;
import java.math.BigDecimal;

public class Validador {

    public static String validarNome(String nome) {
        if (nome.matches("\\d+")) {
            throw new NomeInvalidoOuNuloException("O nome não pode ser números!");
        }

        if (nome.isEmpty()) {
            throw new NomeInvalidoOuNuloException("O nome não pode ser vazio");
        }

        return nome;
    }
    
    public static int validarOpcao(String opcao) {

        if (!opcao.matches("\\d+")) {
            throw new ValorInvalidoException("Digite um número!");
        }

        int valor = Integer.parseInt(opcao);

        if (valor <= 0) {
            throw new ValorInvalidoException("A opção escolhida deve ser maior que 0");
        }

        return valor;

    }

    public static String validarCPF(String cpf) {
        if (!cpf.matches("\\d{11}")) {
            throw new CPFInvalidoException("O CPF deve ser composto por 11 números!");
        }
        return cpf;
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

    public static Categoria validarCategoria(String IDCategoria) {
        if (IDCategoria == null) {
            throw new CategoriaNaoDefinidaException("A categoria da transação não pode ser nula");
        }

        if (!IDCategoria.matches("\\d+")) {
            throw new ValorInvalidoException("Digite um número!");
        }

        int num = Integer.parseInt(IDCategoria);
        if (num < 1 || num > 12) {
            throw new CategoriaNaoDefinidaException("Digite um número de 1 a 12");
        }

        return Categoria.buscarPorId(num);
    }

    
    
    public static Categoria validarCategoria (Categoria categoria, TipoDeCategoria tipoDeCategoria) {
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

    public static BigDecimal validarValor(String v) {
        if (v == null) {
            throw new NullPointerException("O valor de uma transação deve ser não nulo");
        }

        BigDecimal valor = new BigDecimal(v.trim());
        
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValorInvalidoException("O valor da transação deve ser um número maior do que zero");
        }

        return valor;
    }

    public static Titular validarTitular (Titular titular) {
        if (titular == null) {
            throw new NullPointerException("Referência nula para um titular!");
        }

        return titular;
    }
}
