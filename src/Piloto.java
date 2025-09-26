public class Piloto {

    private String nome;
    private String equipe;
    private int idade;
    private int nKart;
    private int pontos;

    public Piloto(String nome, String equipe, int idade, int nKart, int pontos) {
        this.nome = nome;
        this.equipe = equipe;
        this.idade = idade;
        this.nKart = nKart;
        this.pontos = pontos;
    }

    public int getPontos() {
        return pontos;
    }

    @Override
    public String toString() {
        return "\n\nPiloto: " +
                nome + "\nEquipe: " +
                equipe + "\nIdade: " +
                idade + "\nNúmero do Kart: " +
                nKart + "\nPontos: " + pontos;
    }
}