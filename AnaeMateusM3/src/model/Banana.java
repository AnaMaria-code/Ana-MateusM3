package model;

public class Banana extends ComplementoDecorator {
    private static final double PRECO = 1.50;

    public Banana(ItemAcai item) { super(item); }

    @Override
    public String getDescricao() { return itemDecorado.getDescricao() + " + Banana"; }

    @Override
    public double getPreco()     { return itemDecorado.getPreco() + PRECO; }
}
