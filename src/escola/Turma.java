package escola;

public class Turma {

    private String disciplina;
    private String professor;
    private int cargaHoraria;
    private int quantidadeAlunos;
    private Aluno alunos[] = new Aluno[30];

    public Turma(String disciplina, String professor, int cargaHoraria) {
        this.disciplina = disciplina;
        this.professor = professor;
        this.cargaHoraria = cargaHoraria;

    }

    public void insereAluno(Aluno novoAluno) {
        if (quantidadeAlunos < 30) {
            int matriculaGerada = 100 + quantidadeAlunos;
            novoAluno.setNumeroMatricula(matriculaGerada);
            alunos[quantidadeAlunos] = novoAluno;
            quantidadeAlunos++;
        } else {
            System.out.println("Erro: A turma está cheia.");
        }

    }

    public Aluno buscarAluno(int matricula) {
        for (int i = 0; i < quantidadeAlunos; i++) {
            if (alunos[i].getNumeroMatricula() == matricula) {
                return alunos[i];

            }
        }
        return null;
    }


    public void listarTurma() {
        if (quantidadeAlunos == 0){
            System.out.println("A turma não possui alunos matriculados.");
            return;
        }

        double somaMediaTurma = 0;
        for (int i = 0; i < quantidadeAlunos; i++){
            System.out.println(alunos[i].getNomeAluno() + " " + alunos[i].calcularMediaAluno());
            somaMediaTurma += alunos[i].calcularMediaAluno();
        }
        System.out.println("Media geral da turma: " + somaMediaTurma/quantidadeAlunos);



    }

}
