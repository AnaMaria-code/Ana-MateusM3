package model;

public abstract class ComplementoDecorator implements ItemAcai {

    protected final ItemAcai itemDecorado;

    public ComplementoDecorator(ItemAcai item) {
        this.itemDecorado = item;
    }

    @Override
    public String getDescricao() { return itemDecorado.getDescricao(); }

    @Override
    public double getPreco()     { return itemDecorado.getPreco(); }
}
