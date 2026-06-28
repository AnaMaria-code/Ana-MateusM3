package model;

public class Pacoca extends ComplementoDecorator {
    private static final double preco = 2.00;

    public Pacoca(ItemAcai item) { super(item); }

    @Override
    public String getDescricao() { return itemDecorado.getDescricao() + " + Paçoca"; }

    @Override
    public double getPreco()     { return itemDecorado.getPreco() + preco; }
}
