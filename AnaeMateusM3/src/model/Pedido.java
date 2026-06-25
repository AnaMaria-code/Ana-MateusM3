package model;

import java.util.Comparator;

public class Pedido implements Comparable<Pedido> {
    private final Cliente cliente;
    private ItemAcai item;           // substituiu ArrayList<ItemPedido>
    private boolean entrega;
    private final static double taxa_entrega = 10.00f;
    private int formaPagamento;      // 1 = dinheiro, 2 = cartão/pix
    private double valor;
    private double troco;
    private String data;

    public Pedido(Cliente cliente, boolean entrega, String data) {
        this.cliente = cliente;
        this.entrega = entrega;
        this.data = data;
        this.formaPagamento = 0;
        this.valor = 0.00;
        this.troco = 0.00;
    }

    public Cliente getCliente() { return cliente; }
    public ItemAcai getItem() { return item; }
    public boolean isEntrega() { return entrega; }
    public int getFormaPagamento() { return formaPagamento; }
    public double getTroco() { return troco; }
    public String getData() { return data; }

    public void setItem(ItemAcai item) { this.item = item; }
    public void setEntrega(boolean entrega) { this.entrega = entrega; }
    public void setFormaPagamento(int fp) { this.formaPagamento = fp; }
    public void setData(String data) { this.data = data; }

    public double calcularPrecoTotal() {
        valor = (item != null ? item.getPreco() : 0.00);
        if (entrega) valor += taxa_entrega;
        return valor;
    }

    public double calcularTroco(double pago) {
        this.troco = pago - valor;
        return troco;
    }

    public double getValor() { return valor; }

    @Override
    public int compareTo(Pedido outro) {
        return cliente.getNome().compareTo(outro.cliente.getNome());
    }

    @Override
    public String toString() {
        return String.format(
                "Pedido:\n" +
                        "  Cliente : %s\n" +
                        "  Açaí    : %s\n" +
                        "  Entrega : %s%s\n" +
                        "  Valor   : R$ %.2f\n" +
                        "  Troco   : R$ %.2f\n" +
                        "  Data    : %s",
                cliente.getNome(),
                item != null ? item.getDescricao() : "(vazio)",
                entrega ? "Sim" : "Não",
                entrega ? "  (+R$ " + String.format("%.2f", taxa_entrega) + " entrega)" : "",
                valor,
                troco,
                data
        );
    }
}