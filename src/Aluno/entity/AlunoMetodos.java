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
        for(int x = 0; x < alunoListas.getListaNomeAluno().length; x++) {
            double soma = 0;

            //Posição inicial das notas de cada aluno atual, por exemplo: kallebe está na posição 0 então a variavel inicio
            //Irá calcular a posição do aluno vezes a posição das notas correspondentes do aluno
            //No exemplo Kallebe ele está na posição 0 e suas 4 notas estão armazenas da posição 0 a 3
            //E para calcular as outras notas dos alunos separadamente é necessario que a variavel inicio
            //Pegue o valor da posição do aluno e multiplique por numero de notas o kallebe é 0
            // E nas listaNota suas notas estão nas posições 0 a 3, ja a joana está na posição 1 e suas notas de 4 a 7 e assim para cada aluno
            int inicio = x * 4;

            //Está fazendo o calculo somente das posições das notas correspondentes ao aluno aluno posição 0 -> 0 a 3, aluno posição 1 -> 4 a 7
            for(int y = 0; y < 4; y++){
                //Variavel soma ira receber os valores das notas pela sua posição e ira somar todas as posições e receber a variavel soma
                soma = soma + alunoListas.getListaNota()[inicio + y];

            }
            //variavel que irá receber a variavel soma pela posição de cada aluno e irá realizar o calculo da media
            double media = soma / 4;

            //E apos irá setar o valor da media por cada posição
            alunoListas.setMedia(media);

        }
    }

    //Função que exibe todos os dados digitados pelo usuario, que recebe como parametro dentro dela o objeto instaciado da classe Aluno para que aja conexão entre todos os metodos sem necessidade de criar mais objetos instaciados
    public void exibirLista(Aluno alunoListas) {

        //Estrutura de repetição que repete a mensagem com a matricula, nome e media do aluno
        for (int x = 0; x < alunoListas.getListaNomeAluno().length; x++) {
            for (int y = 0; y < 1; y++) {
                System.out.println("O nome dos aluno: " + alunoListas.getListaNomeAluno()[x] + ", que possui a Matricula: " + alunoListas.getListaMatriculaAluno()[x] + ", e sua media final é: " + alunoListas.getMedia());

            }
        }
    }
}
