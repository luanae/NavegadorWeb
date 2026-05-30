public class DuplamenteEncadeada {

    private NoDuplo inicio;
    private NoDuplo fim;
    private NoDuplo atual;

    public DuplamenteEncadeada(){
        this.inicio = null;
        this.fim = null;
        this.atual = null;
    }

    public void addPagina(Pagina pagina){
        NoDuplo novo = new NoDuplo(pagina);
        if (inicio == null){
            inicio = novo;
            fim = novo;
            atual = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
    }

    public void listar(){
        if (inicio == null){
            System.out.println("Histórico vazio!!");
            return;
        }
        NoDuplo atualLista = inicio;
        while (atualLista != null) {
            if (atualLista == atual) {
                System.out.println("Página atual");
            }
            System.out.println(atualLista.pagina);
            System.out.println();
            atualLista = atualLista.proximo;
        }
    }


    public void voltarPagina(){
        if (atual == null || atual.anterior == null){
            System.out.println("Não existe página anterior!");
            return;
        }
        atual = atual.anterior;
        System.out.println("Página atual: ");
        System.out.println(atual.pagina);
    }

    public void avancarPagina(){
        if (atual == null || atual.proximo == null){
            System.out.println("Não existe próxima página!");
            return;
        }
        atual = atual.proximo;
        System.out.println("Página atual: ");
        System.out.println(atual.pagina);
    }

    public void removerPagina(){
        if (inicio == null){
            System.out.println("Histórico vazio!");
            return;
        }
        if (inicio == fim){
            inicio = null;
            fim = null;
            atual = null;
        } else if (atual == inicio){
            inicio = inicio.proximo;
            inicio.anterior = null;
            atual = inicio;
        } else if (atual == fim) {
            fim = fim.anterior;
            fim.proximo = null;
            atual = fim;
        } else {
            atual.anterior.proximo = atual.proximo;
            atual.proximo.anterior = atual.anterior;
            atual = atual.anterior;
        }
        System.out.println("Registro removido!");
    }

}
