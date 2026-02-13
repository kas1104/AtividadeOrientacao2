package AtvPOO;
//Conexões com as classes para executas as funções definidas de cada uma
import Aluno.entity.Aluno;
import Aluno.entity.AlunoMetodos;

import java.util.Scanner;

public class atvPoo {
    public static void main(String[] args) throws Exception{

        //Objeto instanciado da classe AlunoMetodos onde possui todos os metodos com as funções para execução do codigo
        AlunoMetodos alunoObjetoMetodos1 = new AlunoMetodos();

        //Scanner para receber valores digitados pelo usuario
        Scanner sc = new Scanner(System.in);

        //Parametro onde o usuario irá definir o tamanho da lista com a quantidade de alunos que irá colocar
        System.out.println("Digite o tamanho da lista:");
        int tamanho = sc.nextInt();

        //Objeto instanciado da classe Aluno onde ela irá receber a variavel tamanho do usuario e irá atribuir ao atributo tamanho da classe entidade pelo construtor referente
        Aluno alunoNomeLista = new Aluno(tamanho);

        //Novo objeto instanciado da classe alunoListas onde irá realizar todas as demais funções, parametros e metodos
        Aluno alunoListas = new Aluno();

        //Metodo da classe AlunoMetodos onde esta sendo puxando pelo objeto instaciado e que esta passando o objeto alunoLista como parametro para acessar as funções da classe Aluno
        //Metodo que pergunta o nome dos alunos
        alunoObjetoMetodos1.listaNomeAluno(alunoListas);

        //Quebra de linha
        System.out.println();

        //Metodo da classe AlunoMetodos onde esta sendo puxando pelo objeto instaciado e que esta passando o objeto alunoLista como parametro para acessar as funções da classe Aluno
        //Metodo que pergunta as matriculas dos alunos
        alunoObjetoMetodos1.perguntarMatricula(alunoListas);

        //Quebra de linha
        System.out.println();

        //Metodo da classe AlunoMetodos onde esta sendo puxando pelo objeto instaciado e que esta passando o objeto alunoLista como parametro para acessar as funções da classe Aluno
        //Metodo que pergunta as notas dos alunos
        alunoObjetoMetodos1.perguntarNota(alunoListas);

        //Metodo da classe AlunoMetodos onde esta sendo puxando pelo objeto instaciado e que esta passando o objeto alunoLista como parametro para acessar as funções da classe Aluno
        //Metodo que faz a logica para o calculo da media dos alunos, porem incompleto
        alunoObjetoMetodos1.mediaAluno(alunoListas);

        //quebra de linha
        System.out.println();

        //Metodo da classe AlunoMetodos onde esta sendo puxando pelo objeto instaciado e que esta passando o objeto alunoLista como parametro para acessar as funções da classe Aluno
        //Metodo que retorna o nome do aluno com sua matricula e media
        alunoObjetoMetodos1.exibirLista(alunoListas);

    }
}
