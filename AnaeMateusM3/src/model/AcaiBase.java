package model;

public class AcaiBase implements ItemAcai {

    public enum Tamanho {
        P("Pequeno",  8.00),
        M("Médio",   12.00),
        G("Grande",  16.00);

        private final String descricao;
        private final double preco;

        Tamanho(String descricao, double preco) {
            this.descricao = descricao;
            this.preco = preco;
        }
        public String getDescricao(){ return descricao; }
        public double getPreco(){ return preco; }
    }
    private final Tamanho tamanho;

    public AcaiBase(Tamanho tamanho) {
        this.tamanho = tamanho;
    }

    @Override
    public String getDescricao() {
        return "Açaí " + tamanho.getDescricao();
    }

    @Override
    public double getPreco() {
        return tamanho.getPreco();
    }
}
