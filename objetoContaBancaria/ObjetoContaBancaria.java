package encapsulamento.objetoContaBancaria;

import java.util.Scanner;

import encapsulamento.contaBancaria.ContaBancaria;

public class ObjetoContaBancaria {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		ContaBancaria conta = new ContaBancaria(100000.00);
		
		// Saldo inicial
		
		System.out.println("Você possui " + conta.getSaldo() + " na sua conta.");
		
		// Depósito
		
		System.out.print("Qual valor deseja depositar?: ");
		double valorDepositar = ler.nextDouble();
		
		// Mostrar saldo após 2 depósitos
		
		double valorAdicionado = conta.getSaldo() + valorDepositar;
		System.out.println("Agora seu saldo é " + valorAdicionado + " reais");
		
		// Saque
		
		System.out.print("Qual valor deseja sacar?: ");
		double valorSaque = ler.nextDouble();
		double valorTotal = valorAdicionado - valorSaque;
		System.out.println("O valor total após o saque é: " + valorTotal);
		
		// Mostrar após saque
		
		System.out.println("O valor atual é: " + valorTotal);
	}
}
