package uninter;

public abstract class Moeda {
    // Atributo protegido para ser acessado pelas subclasses (Dolar, Euro, Real)
    protected double valor; 

    // Construtor
    public Moeda(double valor) {
        this.valor = valor;
    }
    
    // Método abstrato para a implementação da conversão em cada moeda
    public abstract double converterParaReal();
    
    // Método abstrato para obter uma descrição detalhada da moeda
    public abstract String info();

    // Permite remover a moeda baseada no valor e tipo
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        
        // Verifica se o objeto não é nulo e se são da mesma classe
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Moeda outraMoeda = (Moeda) obj;
        
        // Compara se o valor é o mesmo
        return Double.doubleToLongBits(valor) == Double.doubleToLongBits(outraMoeda.valor);
    }
}
