public class Main {
    public static void main(String[] args) {
        Professor prof = new Professor("Carlos");
        Curso curso = new Curso("Matemática", prof);

        Aluno aluno1 = new Aluno("Ana");
        Aluno aluno2 = new Aluno("Bruno");

        Turma turma = new Turma("Turma A");
        turma.adicionarAluno(aluno1);
        turma.adicionarAluno(aluno2);

        IAvaliacao prova = new Prova();
        IAvaliacao trabalho = new Trabalho();

        System.out.println("Curso: " + curso.getNome() + ", Professor: " + curso.getProfessor().getNome());
        System.out.println(aluno1.getBoletim().gerarInfo());
        System.out.println("Alunos na turma: ");
        for (Aluno a : turma.getAlunos()) {
            System.out.println("- " + a.getNome());
        }

        prova.avaliar();
        trabalho.avaliar();
    }
}