package Aluno.entity;
import java.util.Scanner;

public class AlunoMetodos {

    //Função que pergunta o nome do aluno ao usuario, que recebe como parametro dentro dela o objeto instaciado da classe Aluno para que aja conexão entre todos os metodos sem necessidade de criar mais objetos instaciados
    public void listaNomeAluno(Aluno alunoListas){
        Scanner sc = new Scanner(System.in);

        //Estrutura de repetição que pergunta o nome do aluno ao usuario e o atribui a listaAlunos no construtor
        for(int x = 0; x < alunoListas.getTamanhoLista(); x ++){
            System.out.println("Digite o nome do Aluno: ");
            String nomeAluno = sc.nextLine();

            //Parametro que adiciona o nome a lista de nomes dos alunos
            alunoListas.adicionarListaAlunos(nomeAluno);
        }
    }

    //Função que pergunta a matricula do aluno ao usuario, que recebe como parametro dentro dela o objeto instaciado da classe Aluno para que aja conexão entre todos os metodos sem necessidade de criar mais objetos instaciados
    public void perguntarMatricula(Aluno alunoListas)  throws Exception{
        Scanner sc = new Scanner(System.in);

        //Estrutura de repetição que atribui a matricula a lista de matriculas
        for(int x = 0; x < alunoListas.getTamanhoLista(); x++){
            System.out.println("Digite para cadastrar a matricula do Aluno (Coloque 5 digitos para a matricula):");
            String matricula = sc.nextLine();

            //Parametro que guarda a matricula na memoria
            alunoListas.setMatricula(matricula);

            //Parametro que validade se a matricula tem os valores validos
            alunoListas.getValidaMatricula();

            //Parametro que adiciona a matricula a lista depois de ser validada
            alunoListas.adicionarListaMatricula(matricula);

        }

    }

    //Função que pergunta a nota do aluno ao usuario, que recebe como parametro dentro dela o objeto instaciado da classe Aluno para que aja conexão entre todos os metodos sem necessidade de criar mais objetos instaciados
    public void perguntarNota(Aluno alunoListas) throws Exception{
        Scanner sc = new Scanner(System.in);

        //Estrutura de repetição que atribui cada nota a um usuario
        for(int x = 0; x < alunoListas.getListaNomeAluno().length; x++) {
            for (int y = 0; y < 4; y++) {
                System.out.println("Digite as notas do aluno "  + alunoListas.getListaNomeAluno()[x] + ":");
                Double nota = sc.nextDouble();

                //Parametro que guarda a nota na memoria
                alunoListas.setNota(nota);

                //Parametro que valida se a nota é possui os valores validos
                alunoListas.getValidaNota();

                //Parametro que adiciona o valor da nota a lista de notas do construtor
                alunoListas.adicionarNotaAlunos(nota);
            }

            System.out.println();
        }

    }

    //Função que calcula a media dos alunos, que recebe como parametro dentro dela o objeto instaciado da classe Aluno para que aja conexão entre todos os metodos sem necessidade de criar mais objetos instaciados
    public void mediaAluno(Aluno alunoListas) {

        //Estrutura de repetição incompleta, que possui o objetivo de realizar o calulo das notas dos alunos e retorna a media
        for (int x = 0; x < alunoListas.getListaNomeAluno().length; x++) {
            for (int y = 0; y < 4; y++) {
                Double media = (alunoListas.getListaNota()[0] + alunoListas.getListaNota()[1] + alunoListas.getListaNota()[2] + alunoListas.getListaNota()[3]) / 4;
                alunoListas.setMedia(media);
            }
        }
    }

    //Função que exibe todos os dados digitados pelo usuario, que recebe como parametro dentro dela o objeto instaciado da classe Aluno para que aja conexão entre todos os metodos sem necessidade de criar mais objetos instaciados
    public void exibirLista(Aluno alunoListas) {

        //Estrutura de repetição que repete a mensagem com a matricula, nome e media do aluno
        for (int x = 0; x < alunoListas.getListaNomeAluno().length; x++) {
            for (int y = 0; y < 1; y++) {
                System.out.println("O nome dos aluno: " + alunoListas.getListaNomeAluno()[x] + ", que possui a Matricula: " + alunoListas.getListaMatriculaAluno()[x] + " e a media desse aluno é: " + alunoListas.getMedia());

            }
        }
    }
}
