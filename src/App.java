import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        //Exercicio 2
        String nomeArquivo = "alunos.txt";
        try {

            File arquivo = new File(nomeArquivo);

            if (!arquivo.exists()) {
                arquivo.createNewFile();
                System.out.println("Arquivo criado com sucesso!");
            }

            Scanner sc = new Scanner(System.in);

            int opcao;

            do {

                System.out.println("\nMENU");
                System.out.println("1- Cadastrar alunos");
                System.out.println("2- Exibir lista de alunos");
                System.out.println("3- Mostrar resultados");
                System.out.println("0- Sair");
                System.out.print("Escolha uma opção: ");

                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {

                    case 1:

                        FileWriter fw = new FileWriter(arquivo, true);
                        BufferedWriter bw = new BufferedWriter(fw);

                        System.out.print("Quantos alunos deseja cadastrar? ");
                        int quantidade = sc.nextInt();
                        sc.nextLine();

                        for (int i = 0; i < quantidade; i++) {

                            System.out.print("Nome do aluno: ");
                            String nome = sc.nextLine();

                            System.out.print("Nota do aluno: ");
                            double nota = sc.nextDouble();
                            sc.nextLine();

                            bw.write(nome + ";" + nota);
                            bw.newLine();
                        }

                        bw.close();

                        System.out.println("Alunos cadastrados com sucesso!");
                        break;

                    case 2:

                        BufferedReader brLista = new BufferedReader(new FileReader(arquivo));

                        String linhaLista;

                        System.out.println("\nLISTA DE ALUNOS");

                        while ((linhaLista = brLista.readLine()) != null) {

                            String[] dados = linhaLista.split(";");

                            String nome = dados[0];
                            double nota = Double.parseDouble(dados[1]);

                            System.out.println("Nome: " + nome + " | Nota: " + nota);
                        }

                        brLista.close();
                        break;

                    case 3:

                        BufferedReader br = new BufferedReader(new FileReader(arquivo));

                        String linha;

                        double soma = 0;
                        int totalAlunos = 0;
                        int aprovados = 0;

                        String melhorAluno = "";
                        double maiorNota = -1;

                        while ((linha = br.readLine()) != null) {

                            String[] dados = linha.split(";");

                            String nome = dados[0];
                            double nota = Double.parseDouble(dados[1]);

                            soma += nota;
                            totalAlunos++;

                            if (nota >= 7) {
                                aprovados++;
                            }

                            if (nota > maiorNota) {
                                maiorNota = nota;
                                melhorAluno = nome;
                            }
                        }

                        br.close();

                        if (totalAlunos > 0) {

                            double media = soma / totalAlunos;

                            System.out.println("\nRESULTADOS");
                            System.out.println("Média das notas: " + media);
                            System.out.println("Aluno com maior nota: "
                                    + melhorAluno + " (" + maiorNota + ")");
                            System.out.println("Quantidade de alunos aprovados: "
                                    + aprovados);

                        } else {
                            System.out.println("Nenhum aluno cadastrado.");
                        }

                        break;

                    case 0:
                        System.out.println("Encerrando o programa...");
                        break;

                    default:
                        System.out.println("Opção inválida!");

                }

            } while (opcao != 0);

            sc.close();

        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }

    }
}