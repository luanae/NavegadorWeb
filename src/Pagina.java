public class Pagina {

    public String titulo;
    public String URL;
    public String hora_acesso;

    public Pagina(String titulo, String URL, String hora_acesso){
        this.titulo = titulo;
        this.URL = URL;
        this.hora_acesso = hora_acesso;
    }

    public static void cadastrarPaginas(DuplamenteEncadeada historico){
        historico.addPagina(new Pagina("Google", "https://www.google.com", "10:30"));
        historico.addPagina(new Pagina("Youtube", "https://www.Youtube.com", "10:31"));
        historico.addPagina(new Pagina("GitHub", "https://www.GitHub.com", "10:32"));
        historico.addPagina(new Pagina("ChatGPT", "https://www.chat.com", "10:33"));
        historico.addPagina(new Pagina("FRIV", "https://www.FRIV.com", "10:34"));
    }

    @Override
    public String toString(){
        return "Título: " + this.titulo +
                "\nURL: " + this.URL +
                "\nHora de acesso:: " + this.hora_acesso +
                "\n";
    }
}
