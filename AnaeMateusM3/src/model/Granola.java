package model;

public class Granola extends ComplementoDecorator {
    private static final double preco = 2.50;

    public Granola(ItemAcai item) {
        super(item);
    }

    @Override
    public String getDescricao() {
        return itemDecorado.getDescricao() + " + Granola";
    }

    @Override
    public double getPreco() {
        return itemDecorado.getPreco() + preco;
    }
}