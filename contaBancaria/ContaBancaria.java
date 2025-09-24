package encapsulamento.contaBancaria;

public class ContaBancaria {

	// Atributo privado
	private double saldo;

	// Construtor para inicializar o saldo
	public ContaBancaria(double SaldoInicial) {
		if (SaldoInicial >= 0) {
			this.saldo = SaldoInicial;
		} else {
			this.saldo = 0;
		}
	}

	// Getter para saldo
	public double getSaldo() {
		return saldo;
	}

	// Métodos para depositar dinheiro (só aceita valores positivos)
	public void depositar(double valor) {
		if (valor > 0) { 
			saldo += valor; 
		} else {
			System.out.println("Depósito inválido! Verifique o valor.");
		}
	}

	// Método para sacar dinheiro (não pode sacar mais do que o saldo)
	public void sacar(double valor) {
		if (valor > 0 && valor <= saldo) {
			saldo -= valor; 
			System.out.println("Saque inválido! Verifique o valor.");
		}
	}
}
