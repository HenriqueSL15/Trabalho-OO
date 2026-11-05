package controlegastos.excecoes;

public final class NomeInvalidoException extends RuntimeException {

    public NomeInvalidoException() {
        super("O nome ou a descrição da transação é nula ou vazio.");
    }
}
