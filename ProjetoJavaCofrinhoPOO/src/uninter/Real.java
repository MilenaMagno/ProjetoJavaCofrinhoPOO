package uninter;

public class Real extends Moeda {
    // Taxa de conversão fixa
    private static final double TAXA_CONVERSAO = 1.0; 

    // O construtor recebe apenas o valor
    public Real(double valor) {
        super(valor); // Chama o construtor da classe Moeda
    }
    
    @Override
    public String info() {
        return String.format("Real: R$%.2f", valor);
    }
    
    // Real convertido para Real é ele mesmo
    @Override
    public double converterParaReal() {
        return this.valor * TAXA_CONVERSAO;
    }
    
}
