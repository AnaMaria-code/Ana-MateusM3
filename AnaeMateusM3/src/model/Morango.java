package model;

public class Morango extends ComplementoDecorator {
    private static final double PRECO = 2.00;

    public Morango(ItemAcai item) { super(item); }

    @Override
    public String getDescricao() { return itemDecorado.getDescricao() + " + Morango"; }

    @Override
    public double getPreco()     { return itemDecorado.getPreco() + PRECO; }
}
