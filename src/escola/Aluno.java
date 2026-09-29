package escola;

public class Aluno {
    private int numeroMatricula;
    private String nomeAluno;
    private double notaProva1;
    private double notaProva2;
    private double notaTrabalho;

    public Aluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public int getNumeroMatricula() {
        return numeroMatricula;
    }

    public void setNumeroMatricula(int numeroMatricula) {
        this.numeroMatricula = numeroMatricula;
    }

    public double getNotaProva1() {
        return notaProva1;
    }

    public void setNotaProva1(double notaProva1) {
        this.notaProva1 = notaProva1;
    }

    public String getNomeAluno() {
        return nomeAluno;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public double getNotaProva2() {
        return notaProva2;
    }

    public void setNotaProva2(double notaProva2) {
        this.notaProva2 = notaProva2;
    }

    public double getNotaTrabalho() {
        return notaTrabalho;
    }

    public void setNotaTrabalho(double notaTrabalho) {
        this.notaTrabalho = notaTrabalho;
    }

    public double calcularMediaAluno(){
        double mediaAluno = ((notaProva1 * 2.5) + (notaProva2 * 2.5) + (notaTrabalho * 2.0)) / 7;
        return mediaAluno;

    }
}
