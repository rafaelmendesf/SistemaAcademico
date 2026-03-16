public class TestaAcademico {

    public static void main(String[] args) {

        Aluno a1 = new Aluno(1, "Rafael", "12345", "Engenharia de Software");
        Aluno a2 = new Aluno(2, "Maria", "67890", "Engenharia de Software");

        Disciplina d = new Disciplina(1, "Programacao Orientada a Objetos", "Professor Carlos");

        d.matricularAluno(a1);
        d.matricularAluno(a2);

        d.criarAvaliacao(1, "Prova Semestral");

        Avaliacao av = d.getAvaliacoes().get(0);

        av.adicionarQuestao(1, "Explique o conceito de classe", 2);
        av.adicionarQuestao(2, "Explique heranca", 3);
        av.adicionarQuestao(3, "Explique polimorfismo", 5);

        System.out.println(d);
    }
}