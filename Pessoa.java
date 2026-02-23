public class Pessoa {
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String biotipo;

    public Pessoa(String nome, String cpf, String telefone, String email) {
        this(nome, cpf, telefone, email, "medio");
    }

    public Pessoa(String nome, String cpf, String telefone, String email, String biotipo) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
        this.biotipo = biotipo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBiotipo() {
        return biotipo;
    }

    public void setBiotipo(String biotipo) {
        this.biotipo = biotipo;
    }

    @Override
    public String toString() {
        return "Cliente: " + nome
            + " | CPF: " + cpf
            + " | Telefone: " + telefone
            + " | Email: " + email
            + " | Biotipo: " + biotipo;
    }
}
