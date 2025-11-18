import java.util.ArrayList;

public class Turma {
    private String nome;
    private ArrayList<Aluno> alunos = new ArrayList<>(); // Agregação

    public Turma(String nome) {
        this.nome = nome;
    }

    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public ArrayList<Aluno> getAlunos() { return alunos; }
}