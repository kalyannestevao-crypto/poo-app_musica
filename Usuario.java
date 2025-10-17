public class Usuario {

    // Atributos

    private String nome;
    private String email;
    private Playlist playlistFavorita;

    // Construtor

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.playlistFavorita = new Playlist();
    }

    // Getters

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public Playlist getPlaylistFavorita() {
        return playlistFavorita;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPlaylistFavorita(Playlist PlaylistFavorita) {
        this.playlistFavorita = PlaylistFavorita;
    }

    // Métodos

    public void adicionarMusicaNaPlaylist(Musica Musica) {
        playlistFavorita.adicionarMusica(Musica);
        System.out.println("Música adicionada à playlist de " + nome + ": " + Musica.getTitulo());
    }

    public void exibirPlaylist() {
        System.out.println("Playlist de " + nome + ":");
        playlistFavorita.listarMusicas();
    }
}

