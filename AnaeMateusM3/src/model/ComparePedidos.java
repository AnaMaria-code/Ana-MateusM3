package model;

import java.util.Comparator;

public class ComparePedidos implements Comparator<Pedido> {

    @Override
    public int compare(Pedido p1, Pedido p2) {
        return p1.getCliente().getNome().compareToIgnoreCase(p2.getCliente().getNome());
    }
}
