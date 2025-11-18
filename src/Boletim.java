public class Boletim {
    private Aluno aluno;

    public Boletim(Aluno aluno) {
        this.aluno = aluno;
    }

    public String gerarInfo() {
        return "Boletim do aluno: " + aluno.getNome();
    }
}