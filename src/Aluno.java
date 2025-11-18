public class Aluno {
    private String nome;
    private Boletim boletim; // Composição

    public Aluno(String nome) {
        this.nome = nome;
        this.boletim = new Boletim(this);
    }

    public String getNome() { return nome; }
    public Boletim getBoletim() { return boletim; }
}