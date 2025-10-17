public class Musica {

    //Atributos

    private String titulo;
    private double duracao;
    private String genero;
    private Artista artista;
    private String letra;

    //construtor

    public Musica(String titulo, double duracao, String genero, Artista artista) {
        this.titulo = titulo;
        this.duracao = duracao;
        this.genero = genero;
        this.artista = artista;
        this.letra = "";
}

    //Getters

    public String getTitulo() {
        return titulo;
    }

    public double getDuracao() {
        return duracao;
    }


    public String getGenero() {
        return genero;
    }

    public Artista getArtista() {
        return artista;
    }

    public String getLetra() {
        return letra;
    }

    //Setters

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }


    public void setGenero(String genero) {
        this.genero = genero;
    }


    public void setArtista(Artista artista) {
        this.artista = artista;
    }

     public void setLetra(String letra) {
        this.letra = letra;
    }
    //Metodos

    public void tocar() {
        System.out.println("Tocando: " + titulo);
    }

    public void repetir() {
        System.out.println("Repetindo: " + titulo);

    }
    
    public void pausar() {
        System.out.println("Música \"" + titulo + "\" pausada.");
    }

    public void mostrarLetra() {
        if (letra.isEmpty()) {
            System.out.println("Letra indisponivel.");
        } else {
            System.out.println("Letra de " + titulo + ":");
            System.out.println(letra);
        }
    }

}
