package controlegastos.excecoes;

public abstract class ControleGastosException extends RuntimeException{

    protected ControleGastosException(String msg) {
        super(msg);
    }
    
}
