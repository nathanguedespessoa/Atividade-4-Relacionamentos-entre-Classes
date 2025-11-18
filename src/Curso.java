public class Curso {
    private String nome;
    private Professor professor; // Associação

    public Curso(String nome, Professor professor) {
        this.nome = nome;
        this.professor = professor;
    }

    public String getNome() { return nome; }
    public Professor getProfessor() { return professor; }
}