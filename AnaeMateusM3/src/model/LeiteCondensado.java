package model;

public class LeiteCondensado extends ComplementoDecorator {
    private static final double PRECO = 3.00;

    public LeiteCondensado(ItemAcai item) { super(item); }

    @Override
    public String getDescricao() { return itemDecorado.getDescricao() + " + Leite Condensado"; }

    @Override
    public double getPreco()     { return itemDecorado.getPreco() + PRECO; }
}
