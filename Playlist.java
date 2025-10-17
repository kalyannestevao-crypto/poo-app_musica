import java.util.ArrayList;

public class Playlist {

    // Atributos
    private String nome;
    private ArrayList<Musica> Musicas;

    // Construtor
    public Playlist() {
        this.nome = nome;
        this.Musicas = new ArrayList<>();
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public ArrayList<Musica> getMusicas() {
        return Musicas;
    }

    // Setters
    public void setNome(String nome) {
    this.nome = nome;
    }

    // Métodos
    public void adicionarMusica(Musica musica) {   
        Musicas.add(musica);
        System.out.println("Música \"" + musica.getTitulo() + "\" adicionada à playlist \"" + nome + "\".");
    }

    public void listarMusicas() {
        if (Musicas.isEmpty()) {
            System.out.println("A playlist \"" + nome + "\" está vazia.");
        } else {
            System.out.println("Músicas na playlist \"" + nome + "\":");
            int i = 1;
            for (Musica m : Musicas) {
                System.out.println(i + ". " + m.getTitulo() + " - " + m.getArtista().getNome());
                i++;
            }
        }
    }

    public void removerMusica(String titulo) {
        boolean removida = false;
        for (Musica m : Musicas) {
            if (m.getTitulo().equalsIgnoreCase(titulo)) {
                Musicas.remove(m);
                System.out.println("Música \"" + titulo + "\" removida da playlist.");
                removida = true;
                break;
            }
        }
        if (!removida) {
            System.out.println("Música \"" + titulo + "\" não encontrada na playlist.");
        }
     }

    public void tocarMusicas() {
         if (Musicas.isEmpty()) {
            System.out.println("A playlist está vazia.");
        } else {
            System.out.println("Tocando playlist: " + nome);
            for (Musica m : Musicas) {
            m.tocar();
            }
        }
    }
}