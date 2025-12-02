package MyGymJava;


import model.*;
import enums.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        controller.AlunoController alunoController = new controller.AlunoController();
        controller.ModalidadeController modalidadeController = new controller.ModalidadeController();
        controller.MatriculaController matriculaController = new controller.MatriculaController();
        controller.AcessoController acessoController = new controller.AcessoController();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MyGym ===");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Listar Alunos");
            System.out.println("3 - Alterar Status do Aluno");
            System.out.println("4 - Criar Modalidade");
            System.out.println("5 - Matricular Aluno em Modalidades");
            System.out.println("6 - Realizar Check-in");
            System.out.println("0 - Sair");

            System.out.print("Opção: ");
            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.print("Telefone: ");
                    String tel = sc.nextLine();

                    alunoController.cadastrar(nome, cpf, tel);
                    System.out.println("Aluno cadastrado com sucesso!");
                    break;

                case 2:
                    alunoController.listar();
                    break;

                case 3:
                    alunoController.listar();
                    System.out.print("ID do aluno: ");
                    Long id = sc.nextLong();

                    System.out.println("1- ATIVO / 2- INADIMPLENTE");
                    int st = sc.nextInt();

                    alunoController.alterarStatus(
                            id,
                            st == 1 ? StatusAluno.ATIVO : StatusAluno.INADIMPLENTE
                    );
                    System.out.println("Status alterado com sucesso!");
                    break;

                case 4:
                    System.out.println("1 - MUSCULACAO");
                    System.out.println("2 - AEROBICA");
                    int mod = sc.nextInt();

                    TipoModalidade tipo = (mod == 1) ? TipoModalidade.MUSCULACAO : TipoModalidade.AEROBICA;

                    modalidadeController.criar(tipo);
                    System.out.println("Modalidade criada com sucesso!");
                    modalidadeController.listar();
                    break;

                case 5:
                    alunoController.listar();
                    System.out.print("ID do aluno para matricular: ");
                    Long idAluno = sc.nextLong();

                    Aluno aluno = alunoController.buscarPorId(idAluno);
                    if (aluno == null) {
                        System.out.println("Aluno não encontrado!");
                        break;
                    }

                    modalidadeController.listar();
                    System.out.print("Quantas modalidades deseja matricular? ");
                    int qtd = sc.nextInt();

                    List<Modalidade> lista = new ArrayList<>();

                    for (int i = 0; i < qtd; i++) {
                        System.out.print("ID da modalidade: ");
                        Long idMod = sc.nextLong();

                        Modalidade m = modalidadeController.buscarPorId(idMod);
                        if (m != null) {
                            lista.add(m);
                        } else {
                            System.out.println("Modalidade com ID " + idMod + " não encontrada!");
                        }
                    }

                    if (!lista.isEmpty()) {
                        matriculaController.matricular(aluno, lista);
                        System.out.println("Matrícula realizada com sucesso!");
                        matriculaController.listar();
                    } else {
                        System.out.println("Nenhuma modalidade válida foi selecionada!");
                    }
                    break;

                case 6:
                    matriculaController.listar();
                    System.out.print("ID da matrícula para check-in: ");
                    Long idMat = sc.nextLong();

                    Matricula m = matriculaController.buscarPorId(idMat);
                    if (m == null) {
                        System.out.println("Matrícula não encontrada!");
                        break;
                    }

                    acessoController.realizarCheckIn(m);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    sc.close();
                    return;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
    }
}
