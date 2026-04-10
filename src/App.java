import java.util.Scanner;
import java.util.ArrayList;

class aluno {
    String nome;
    String matricula;
    double media;

    public aluno(String nome, String matricula, double media) {
        this.nome = nome;
        this.matricula = matricula;
        this.media = media;
    }
}

public class App {
    static ArrayList<aluno> alunos = new ArrayList<>();
    public static void main(String[] args) throws Exception {
      Scanner ler = new Scanner(System.in);
      int opcao;
      double nota = 0;
      double media = 0;
      do{
            System.out.println("Bem-vindo ao sistema escolar");  
            System.out.println("Menu");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Adicionar notas");
            System.out.println("3 - Listar alunos");
            System.out.println("4 - Ver situação do aluno");
            System.out.println("0 - Sair");
            System.out.println("Digite o número do que desejá fazer");
            opcao = ler.nextInt();
            ler.nextLine(); // <-- limpa o ENTER
            switch (opcao) {
                case 1:
                    System.out.println("Digite o nome do aluno");
                    String nome = ler.nextLine();

                    System.out.println("Digite a matricula");
                    String matricula = ler.nextLine();


                    cadastrarAluno(nome, matricula, nota);
                break;

                case 2:
                    System.out.println("Digite o número da matricula do aluno");
                    matricula = ler.nextLine();

                    int notas;
                    System.out.println("Digite a quantidade de notas a serem adicionadas");
                    notas = ler.nextInt();
                    nota = 0;
                    for (int i = 0; i < notas; i++){
                        System.out.println("Digite a nota");
                        nota = nota + ler.nextDouble();
                        ler.nextLine();
                    }
                    media = nota/notas;

                    adicionarNota(media, matricula);
                break;

                case 3:
                    lista();
                break;

                case 4:
                    System.out.println("Digite o número da matricula do aluno");
                    matricula = ler.nextLine();
                    situacao(matricula);
                break;
                
                case 0:
                break;
                default:
                    System.out.println("Opção invalida, por favor digite um número válido");
                    opcao = ler.nextInt();
                break;
            } 
        }while(opcao != 0);
    } 
    public static void cadastrarAluno(String nome, String matricula, double media){
        aluno a1 = new aluno(nome, matricula, 0);
        alunos.add(a1);

        System.out.println("Aluno cadastrado!");
    }

    public static void lista() {

        System.out.println("\nAlunos cadastrados");

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (aluno a : alunos) {
            System.out.println("Nome: " + a.nome);
            System.out.println("Matricula: " + a.matricula);
            System.out.println("Média: " + a.media);
            System.out.println("----------------------");
        }
    }

    public static void adicionarNota(double media, String matricula){
        for (aluno a : alunos) {
            if (a.matricula.equals(matricula)) {
                a.media = media;
                System.out.println("Média adicionada com sucesso!");
                return;
            }
        }

        System.out.println("Aluno não encontrado!");
    }

    public static void situacao(String matricula){
        for (aluno a : alunos) {
            if (a.matricula.equals(matricula)) {
                System.out.println("Sua média é: " + a.media);
                if(a.media >= 7.0){
                    System.out.println("Aluno aprovado");
                }else if(a.media >= 5 && a.media < 7){
                    System.out.println("Aluno de recuperação");
                }else{
                    System.out.println("Aluno reprovado");
                }
            }
        }
    }

    
}
