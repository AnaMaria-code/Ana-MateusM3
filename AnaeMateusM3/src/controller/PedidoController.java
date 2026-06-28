package controller;

import model.*;
import view.AcaiView;
import java.util.ArrayList;

public class PedidoController {

    private final AcaiView view;
    private final ArrayList<Cliente> clientes = new ArrayList<>();
    private final ArrayList<Pedido> pedidos = new ArrayList<>();

    public PedidoController(AcaiView view) {
        this.view = view;
        clientes.add(new Cliente("Dante",   "48999905666"));
        clientes.add(new Cliente("Nicolas", "48999772076"));
    }

    public void iniciar() {
        view.exibirMensagem("Sistema de Pedidos de Açai");
        int opt;
        do {
            view.exibirMenuPrincipal();
            opt = view.lerInteiro();
            view.lerTexto();
            switch (opt) {
                case 1 -> cadastrarCliente();
                case 2 -> listarPedidos();
                case 3 -> fazerPedido();
                case 4 -> view.exibirMensagem("Sistema finalizado.");
                default -> view.exibirMensagem("Opção inválida.");
            }
        } while (opt != 4);
    }

    private void cadastrarCliente() {
        view.exibirMensagem("Nome");
        String nome = view.lerTexto();
        view.exibirMensagem("Telefone:");
        String tel = view.lerTexto();

        for (Cliente c : clientes) {
            if (c.getNome().equals(nome) && c.getTelefone().equals(tel)) {
                view.exibirMensagem("Cliente já cadastrado.");
                return;
            }
        }
        clientes.add(new Cliente(nome, tel));
        view.exibirMensagem("Cliente cadastrado com sucesso.");
    }

    private void listarPedidos() {
        pedidos.sort(new ComparePedidos());
        view.exibirPedidos(pedidos);
    }

    private void fazerPedido() {
        view.exibirMensagem("Nome do cliente:");
        String nome = view.lerTexto();
        Cliente cliente = buscarCliente(nome);
        if (cliente == null) {
            view.exibirMensagem("Cliente não encontrado.");
            return;
        }
        char o;
        do {
            view.exibirMensagem("Para entrega? S/N");
            o = view.lerChar();
        } while (o != 'S' && o != 'N');

        boolean entrega = (o == 'S');
        view.lerTexto();
        if (entrega) {
            view.exibirMensagem("Endereço de entrega:");
            cliente.setEndereco(view.lerTexto());
        }

        view.exibirMensagem("Data do pedido:");
        String data = view.lerTexto();

        ItemAcai item = escolherTamanho();
        item = adicionarComplementos(item);

        Pedido pedido = new Pedido(cliente, entrega, data);
        pedido.setItem(item);

        int formaPag;
        do {
            view.exibirMensagem("Forma de pagamento:\n1) Dinheiro\n2) Cartão/Pix");
            formaPag = view.lerInteiro();
            view.lerTexto(); // limpa \n do buffer
        } while (formaPag != 1 && formaPag != 2);
        pedido.setFormaPagamento(formaPag);

        double total = pedido.calcularPrecoTotal();
        view.exibirMensagem(String.format("Valor total: R$ %.2f", total));

        if (formaPag == 1) {
            double pago;
            do {
                view.exibirMensagem("Valor pago em dinheiro:");
                pago = view.lerDouble();
                view.lerTexto(); // limpa \n do buffer
                if (pago < total) view.exibirMensagem("Valor insuficiente.");
            } while (pago < total);
            double troco = pedido.calcularTroco(pago);
            view.exibirMensagem(String.format("Troco: R$ %.2f", troco));
        }

        pedidos.add(pedido);
        view.exibirResumoPedido(pedido);
    }

    private ItemAcai escolherTamanho() {
        int op;
        do {
            view.exibirMenuTamanho();
            op = view.lerInteiro();
            view.lerTexto(); // limpa \n do buffer
            if (op < 1 || op > 3) view.exibirMensagem("Opção inválida. Escolha 1, 2 ou 3.");
        } while (op < 1 || op > 3);

        return switch (op) {
            case 1 -> new AcaiBase(AcaiBase.Tamanho.P);
            case 2 -> new AcaiBase(AcaiBase.Tamanho.M);
            default -> new AcaiBase(AcaiBase.Tamanho.G);
        };
    }

    private ItemAcai adicionarComplementos(ItemAcai item) {
        while (true) {
            view.exibirMenuComplementos(item.getDescricao(), item.getPreco());
            int opcao = view.lerInteiro();
            view.lerTexto();
            if (opcao == 0) break;

            ItemAcai novo = aplicarComplemento(item, opcao);
            if (novo == null) {
                view.exibirMensagem("Complemento inválido");
            } else {
                item = novo;
                view.exibirMensagem("Complemento adicionado!");
            }
        }
        return item;
    }

    private ItemAcai aplicarComplemento(ItemAcai item, int opcao) {
        return switch (opcao) {
            case 1 -> new Granola(item);
            case 2 -> new LeiteCondensado(item);
            case 3 -> new Morango(item);
            case 4 -> new Banana(item);
            case 5 -> new Pacoca(item);
            default -> null;
        };
    }

    private Cliente buscarCliente(String nome) {
        for (Cliente c : clientes)
            if (c.getNome().equals(nome)) return c;
        return null;
    }
}