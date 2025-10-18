package uninter;

public class Euro extends Moeda {
    // Taxa de conversão fixa
    private static final double TAXA_CONVERSAO = 6.00;

    // O construtor recebe apenas o valor, pois a taxa é fixa
    public Euro(double valor) {
        super(valor); // Chama o construtor da classe Moeda
    }
    
    @Override
    public String info() {
        return String.format("Euro: €%.2f (Taxa: R$%.2f)", valor, TAXA_CONVERSAO);
    }
    
    // Converte o valor do Euro para Real
    @Override
    public double converterParaReal() {
        return this.valor * TAXA_CONVERSAO;
    }
    
}