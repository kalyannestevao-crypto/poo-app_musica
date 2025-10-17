public class Artista {

    // Atributos

    private String nome;
    private String generoMusical;

    // Construtor

    public Artista(String nome, String generoMusical) {
        this.nome = nome;
        this.generoMusical = generoMusical;
    }

    // Getters

    public String getNome() {
        return nome;
    }

    public String getGeneroMusical() {
        return generoMusical;
    }

    // Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }

    // Métodos 

    public void apresentar() {
        System.out.println("Artista: " + nome + ", gênero: " + generoMusical);
    }

    public void atualizarEstilo(String novoGenero) {
    System.out.println(nome + " agora atua no gênero " + novoGenero);
    this.generoMusical = novoGenero;
}

   
}
