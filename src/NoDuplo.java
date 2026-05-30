public class NoDuplo {

    public Pagina pagina;
    public NoDuplo anterior;
    public NoDuplo proximo;

    public NoDuplo(Pagina pagina){
        this.pagina = pagina;
        this.anterior = null;
        this.proximo = null;
    }
}
