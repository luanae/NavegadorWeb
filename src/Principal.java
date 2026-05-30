import java.util.Scanner;

public class Principal {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        DuplamenteEncadeada historico = new DuplamenteEncadeada();
        Pagina.cadastrarPaginas(historico);
        int opcao = 1;

        while (opcao != 0) {
            System.out.println("---MENU---");
            System.out.println("1 - Avançar página");
            System.out.println("2 - Voltar página");
            System.out.println("3 - Visualizar histórico completo");
            System.out.println("4 - Remover página do histórico");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();
            System.out.println("Opção escolhida: " + opcao);
            System.out.println("\n");

            switch (opcao){
                case 1:
                    historico.avancarPagina();
                    break;

                case 2:
                    historico.voltarPagina();
                    break;

                case 3:
                    historico.listar();
                    break;

                case 4:
                    historico.removerPagina();
                    break;

                case 0:
                    System.out.println("Saindo do menu!");
                    break;

                default:
                    System.out.println("Informe uma opção válida!");
            }
        }
    }
}
