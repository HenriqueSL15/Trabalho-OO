package controlegastos.modelo;

public class Titular {

    // Contador Global dos IDs dos Titulares
    private static int IDs = 1;

    private final int ID;
    private String nome;
    private String cpf;

    public Titular(String nome, String cpf) {
        this.ID = IDs++;
        this.nome = nome;
        this.cpf = cpf;
    }

    // GETTERS
    public int getID() {
        return ID;
    }
    public String getNome() {
        return nome;
    }
    public String getCpf() {
        return cpf;
    }

    // SETTERS
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
