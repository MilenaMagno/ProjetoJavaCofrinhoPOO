package uninter;

public class Dolar extends Moeda {
    // Taxa de conversão fixa
    private static final double TAXA_CONVERSAO = 5.00; 

    // O construtor recebe apenas o valor, pois a taxa é fixa
    public Dolar(double valor) {
        super(valor); // Chama o construtor da classe Moeda
    }
    
    @Override
    public String info() {
        return String.format("Dólar: $%.2f  (Taxa: R$%.2f )", valor, TAXA_CONVERSAO);
    }
    
    // Converte o valor do Dólar para Real
    @Override
    public double converterParaReal() {
        return this.valor * TAXA_CONVERSAO;
    }
    
}
