package aplicacao;

import java.util.Scanner;

import escola.Aluno;
import escola.Turma;

public class AppGerenciamento {

    static Scanner scanner = new Scanner(System.in);
    static Turma turma = new Turma("Matematica", "Deninho", 100);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {

        int opcao;

        do {
            menu();
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    inserirAluno();
                    break;

                case 2:
                    registrarNota1();
                    break;

                case 3:
                    registrarNota2();
                    break;

                case 4:
                    registrarNotaTrabalho();
                    break;

                case 5:
                    listarTurma();
                    break;

                case 6:
                    System.out.println("");
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("");
                    System.out.println("Opção invalida.");
            }
        } while (opcao != 6);

    }

    public static void menu() {

        System.out.println("");
        System.out.println("    MENU    ");
        System.out.println("1 - Registrar aluno");
        System.out.println("2 - Registrar nota da primeira avaliação");
        System.out.println("3 - Registrar nota da segunda avaliação");
        System.out.println("4 - Registrar nota do trabalho");
        System.out.println("5 - Listar turma");
        System.out.println("6 - Sair");

        System.out.println("Escolha uma opção");
        System.out.println("");

    }

    public static void inserirAluno() {
        System.out.print("Digite o nome do aluno: ");
        String nome = scanner.nextLine();

        Aluno novoAluno = new Aluno(nome);
        turma.insereAluno(novoAluno);
    }

    public static void registrarNota1() {
        System.out.println("Digite o número de matricula do aluno: ");
        int matricula = scanner.nextInt();

        Aluno alunoEncontrado = turma.buscarAluno(matricula);

        if (alunoEncontrado != null) {
            System.out.println("Aluno encontrado: " + alunoEncontrado.getNomeAluno());
            System.out.println("Digite a nota da primeira avaliação: ");
            double notaLida = scanner.nextDouble();

            alunoEncontrado.setNotaProva1(notaLida);

            System.out.println("Nota registrada.");
        } else {
            System.out.println("Erro: Aluno não encontrado.");
        }


    }

    public static void registrarNota2() {
        System.out.println("Digite o número de matricula do aluno: ");
        int matricula = scanner.nextInt();

        Aluno alunoEncontrado = turma.buscarAluno(matricula);

        if (alunoEncontrado != null) {
            System.out.println("Aluno encontrado: " + alunoEncontrado.getNomeAluno());
            System.out.println("Digite a nota da segunda avaliação: ");
            double notaLida = scanner.nextDouble();

            alunoEncontrado.setNotaProva2(notaLida);

            System.out.println("Nota registrada.");
        } else {
            System.out.println("Erro: Aluno não encontrado.");
        }


    }

    public static void registrarNotaTrabalho() {
        System.out.println("Digite o número de matricula do aluno: ");
        int matricula = scanner.nextInt();

        Aluno alunoEncontrado = turma.buscarAluno(matricula);

        if (alunoEncontrado != null) {
            System.out.println("Aluno encontrado: " + alunoEncontrado.getNomeAluno());
            System.out.println("Digite a nota do trabalho: ");
            double notaLida = scanner.nextDouble();

            alunoEncontrado.setNotaTrabalho(notaLida);

            System.out.println("Nota registrada.");
        } else {
            System.out.println("Erro: Aluno não encontrado.");
        }


    }

    public static void listarTurma() {
        turma.listarTurma();
    }

}
