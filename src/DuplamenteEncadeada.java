import java.util.LinkedList;

public class DuplamenteEncadeada {

    private LinkedList<Pagina> historico;
    private int atual;

    public DuplamenteEncadeada(){
        this.historico = new LinkedList<>();
        this.atual = 0;
    }

    public void addPagina(Pagina pagina){
        historico.add(pagina);
    }

    public void exibirAtual(){
        if(historico.isEmpty()){
            System.out.println("Histórico vazio!");
            return;
        }
        System.out.println("Página atual: ");
        System.out.println(historico.get(atual));
    }

    public void listar(){
        if (historico.isEmpty()){
            System.out.println("Histórico vazio!");
            return;
        }
        for (int i = 0; i < historico.size(); i ++){
            if (i == atual){
                System.out.println("Página atual: ");
            }
            System.out.println(historico.get(i));
        }
    }

    public void voltarPagina(){
        if (historico.isEmpty() || atual == 0){
            System.out.println("Não existe página anterior!");
            return;
        }
        atual--;
        exibirAtual();
    }

    public void avancarPagina(){
        if (historico.isEmpty() || atual == historico.size() - 1){
            System.out.println("Não existe próxima página!");
            return;
        }
        atual++;
        exibirAtual();
    }

    public void removerPagina(){
        if (historico.isEmpty()){
            System.out.println("Histórico vazio!");
            return;
        }
        historico.remove(atual);
        if (historico.isEmpty()){
            atual = 0;
        } else if (atual >= historico.size()){
            atual = historico.size() - 1;
        }
        System.out.println("Registro removido!");
    }
}
