package uninter;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		int opcao;
		
		Cofrinho cofrinho = new Cofrinho();
		// Menu
		System.out.println("------ Menu Cofrinho ------");
		System.out.println("1 - Adicionar Moeda");
		System.out.println("2 - Remover Moeda");
		System.out.println("3 - Listar Moeda");
		System.out.println("4 - Total de Moedas (convertido para Real)");
		System.out.println("0 - Encerrar");
		System.out.println(" O que voce deseja?");
		opcao=teclado.nextInt();
		
		 // Variáveis
		int tipoMoeda;
		double valor,valorDolar,valorEuro,valorReal;
		Moeda moeda;
		
		while(opcao!=0) {
			
			switch(opcao) {
			
			case 1: // Adicionar Moeda
                System.out.println("Qual tipo de moeda?");
                do {
                    System.out.println("1 - Dolar");
                    System.out.println("2 - Euro");
                    System.out.println("3 - Real");
                    System.out.print("Tipo: ");
                    tipoMoeda = teclado.nextInt();
                } while (tipoMoeda < 1 || tipoMoeda > 3);
                
                System.out.print("Qual o valor? ");
                valor = teclado.nextDouble();
                
                moeda = null; 
                
                if (tipoMoeda == 1) { // Dolar (TAXA FIXA)
                    moeda = new Dolar(valor); // A taxa de 5.00
                } else if (tipoMoeda == 2) { // Euro (TAXA FIXA)
                    moeda = new Euro(valor); // A taxa de 6.00
                } else { // Real (TAXA FIXA)
                    moeda = new Real(valor); // // A taxa de 1.00
                }
                
                if (moeda != null) {
                    cofrinho.adicionar(moeda);
                    System.out.println("Moeda adicionada com sucesso!");
                }
                break;

            case 2: // Remover Moeda
                System.out.println("Qual tipo de moeda a ser removida?");
                do {
                    System.out.println("1 - Dolar");
                    System.out.println("2 - Euro");
                    System.out.println("3 - Real");
                    System.out.print("Tipo: ");
                    tipoMoeda = teclado.nextInt();
                } while (tipoMoeda < 1 || tipoMoeda > 3);
                
                System.out.print("Qual o valor deseja remover? ");
                valor = teclado.nextDouble();
                
                moeda = null; 

                // Cria um objeto "modelo" com a taxa FIXA
                if (tipoMoeda == 1) { // Dolar
                    moeda = new Dolar(valor);
                } else if (tipoMoeda == 2) { // Euro
                    moeda = new Euro(valor);
                } else { // Real
                    moeda = new Real(valor); // Real
                }

                if (moeda != null && cofrinho.remover(moeda)) {
                    System.out.println("Moeda removida com sucesso!");
                } else {
                    System.out.println("ERRO: Moeda não encontrada no cofrinho ou dados incorretos.");
                }
                break;
                
			case 3:
				cofrinho.listagemMoedas();
				break;
				
			case 4:
				double total = cofrinho.totalConvertido();
				System.out.println("Valor total no cofrinho (convertido para Real): R$ " + total);
				break;
				
			default:
				System.out.println("Opcao invalida!");				
			}
			
			System.out.println("------ Menu Cofrinho ------");
			System.out.println("1 - Adicionar Moeda");
			System.out.println("2 - Remover Moeda");
			System.out.println("3 - Listar Moeda");
			System.out.println("4 - Total de Moedas (convertido para Real)");
			System.out.println("0-Encerrar");
			System.out.println(" O que voce deseja?");
			opcao=teclado.nextInt();						
		}
			
	}
}
