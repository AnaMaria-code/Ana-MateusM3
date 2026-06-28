package view;
import model.Pedido;
import java.util.ArrayList;
import java.util.Scanner;

public class AcaiView {

    private final Scanner scanner = new Scanner(System.in);

    public void exibirMenuPrincipal() {
        System.out.println("1) Cadastrar cliente");
        System.out.println("2) Listar pedidos");
        System.out.println("3) Fazer pedido");
        System.out.println("4) Sair");
        System.out.print("Opção: ");
    }

    public void exibirMenuTamanho() {
        System.out.println("Escolha o tamanho:");
        System.out.println("1- Pequeno (P) R$  8,00");
        System.out.println("2- Médio (M) R$ 12,00");
        System.out.println("3- Grande (G) R$ 16,00");
        System.out.print("Opção: ");
    }

    public void exibirMenuComplementos(String descricaoAtual, double precoAtual) {
        System.out.println("COMPLEMENTOS ");
        System.out.println("1- Granola - R$ 2,50");
        System.out.println("2- Leite Condensado R$ 3,00");
        System.out.println("3- Morango - R$ 2,00 ");
        System.out.println("4- Banana - R$ 1,50");
        System.out.println("5- Paçoca - R$ 2,00");
        System.out.println("0- Finalizar pedido");
        System.out.println(" Atual: " + descricaoAtual);
        System.out.println("Subtotal: " + precoAtual);
        System.out.println("Opção: ");
    }

    public void exibirPedidos(ArrayList<Pedido> pedidos) {
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido cadastrado.");
            return;
        }
        for (Pedido p : pedidos) {
            System.out.println(p);
        }
    }
    public void exibirResumoPedido(Pedido pedido) {
        System.out.println("Pedido realizado");
        System.out.println(pedido);
    }

    public void exibirMensagem(String msg) {
        System.out.println("\n" + msg);
    }
    public int lerInteiro() {
        return scanner.nextInt();
    }

    public double lerDouble() {
        return scanner.nextDouble();
    }

    public String lerTexto() {
        return scanner.nextLine();
    }

    public char lerChar() {
        return scanner.next().charAt(0);
    }
}