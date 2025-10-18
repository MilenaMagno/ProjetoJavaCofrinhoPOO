package uninter;

import java.util.ArrayList;

public class Estoque {
    // ATRIBUTO PRIVADO: Garante que a lista só pode ser manipulada 
    // pelos métodos desta classe, protegendo o encapsulamento.
    private ArrayList<Moeda> listaMoeda = new ArrayList<>();

    // MÉTODO PÚBLICO: Permite adicionar uma moeda de forma controlada
    public void adicionar(Moeda c) {
        listaMoeda.add(c);
    }

    // MÉTODO PÚBLICO: Permite remover uma moeda de forma controlada
    public boolean remover(Moeda c) {
        return listaMoeda.remove(c);
    }

    // MÉTODO PÚBLICO: Permite listar o conteúdo da lista (apenas leitura)
    public void listar() {
        if (listaMoeda.isEmpty()) {
            System.out.println("O cofrinho está vazio.");
            return;
        }
        System.out.println("--- Moedas no Cofrinho ---");
        for (Moeda c : listaMoeda) {
            System.out.println(c.info()); 
        }
        System.out.println("--------------------------");
    }

    // MÉTODO PÚBLICO: Permite calcular o total (apenas leitura)
    public double calcularTotalConvertido() {
        double totalEmReal = 0.0;
        for (Moeda moedas : listaMoeda) {
            totalEmReal += moedas.converterParaReal();
        }
        return totalEmReal;
    }
}