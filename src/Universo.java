import java.util.List;

public class Universo {
    private String nome;
    private List<Pergunta> perguntas;

    public Universo(String nome, List<Pergunta> perguntas) {
        this.nome = nome;
        this.perguntas = perguntas;
    }

    public String getNome() {
        return nome;
    }

    public List<Pergunta> getPerguntas() {
        return perguntas;
    }
}