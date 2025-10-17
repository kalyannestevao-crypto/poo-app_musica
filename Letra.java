public class Letra {

    private String idioma;
    private String conteudo;

    // Construtor

    public Letra(String idioma, String conteudo) {
        this.idioma = idioma;
        this.conteudo = conteudo;
    }

    // Getters

    public String getIdioma() {
        return idioma;
    }

    public String getConteudo() {
        return conteudo;
    }

    // Setters

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    // Métodos 
    
    public boolean estaDisponivel() {
        return conteudo != null && !conteudo.isEmpty();
    }

    public void exibir() {
        if (estaDisponivel()) {
            System.out.println("Letra (" + idioma + "):");
            System.out.println(conteudo);
        } else {
            System.out.println("Letra indisponivel.");
        }
    }
}
