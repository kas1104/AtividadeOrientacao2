package Aluno.entity;

public class Aluno {

    //Atributos da Classe Aluno
    private String matricula;
    private Double nota;
    private Double media;
    private static int tamanhoLista;
    private static int contadorNome;
    private static int contadorMatricula;
    private static int contadorNota;
    private String[] listaNome;
    private String[] listaMatricula;
    private Double[] listaNota;

        //Construtor que recebe os valores de nota e matricula para retornarem a validação
    public Aluno(String matricula, Double nota) throws Exception{
        this.matricula = matricula;
        this.nota = nota;

    }

    //Construtor responsavel por receber e atribuir o tamanho da lista definido pelo usuario
    public Aluno(int tamanhoLista){
        Aluno.tamanhoLista = tamanhoLista;
    }

    //Construtor atribui o valor do atributo tamanho ao tamanho das listas
    public Aluno(){

        listaNome = new String[tamanhoLista];
        listaMatricula = new String[tamanhoLista];
        listaNota = new Double[tamanhoLista * 4];
    }

    //Lista Nota dos Alunos
    //Metodo que pega os valores da lista Nota
    public Double[] getListaNota(){
        return listaNota;
    }

    //Função que adiciona as notas a lista notasAlunos
    public void adicionarNotaAlunos(Double notasAlunos) {
        listaNota[contadorNota] = notasAlunos;
        contadorNota++;
    }

    //Lista matricula dos alunos
    //Metodo que pega os valores da lista matriculaAluno
    public String[] getListaMatriculaAluno(){
        return listaMatricula;
    }

    //Função que adiciona as notas a lista matriculaAluno
    public void adicionarListaMatricula(String matriculaAluno){
            listaMatricula[contadorMatricula] = matriculaAluno;
            contadorMatricula++;
    }

    //Lista nome dos Alunos
    //Metodo que pega os valores da listaNome
    public String[] getListaNomeAluno() {
        return listaNome;
    }

    //Função que adiciona os nomes a lista nomeAluno
    public void adicionarListaAlunos(String nomeAluno) {
        listaNome[contadorNome] = nomeAluno;
        contadorNome++;
    }

    //Tamanho lista
    //Função que retorna o valor do tamanho das listas definido pelo usuario
    public int getTamanhoLista() {
        return tamanhoLista;
    }

    //Media
    //Função que pega a media do aluno
    public Double getMedia() {
        return media;
    }

    //Função que define a media do aluno
    public void setMedia(Double media) {
        this.media = media;
    }

    //Matricula
    //Função que define a matricula do aluno
    public void setMatricula(String matricula){
        this.matricula = matricula;
    }

    //Nota
    //Função que define a nota do aluno
    public void setNota(Double nota){
            this.nota = nota;
    }


    //Metodo que valida se a matricula está correta
    private String validaMatricula(String matricula) throws Exception{

        if(matricula.length() != 5) {
            throw new Exception("Digite uma matricula valida");
        }
        return matricula;
    }

    //Metodo que valida se os valores da nota estão corretos
    private Double validaNota(Double nota) throws Exception{

        if(nota < 0 || nota > 10) {
            throw new Exception ("Digite uma nota certa!!");
        }
        return nota;
    }

    //Função que retorna a nota o valor depois de ter passado pela função de validação de nota
    public void getValidaNota() throws Exception{
        this.nota = validaNota(nota);
    }

    //Função que retorna a matricula o valor depois de ter passado pela função de validação de matricula
    public void getValidaMatricula() throws Exception {
        this.matricula = validaMatricula(matricula);
    }
}
