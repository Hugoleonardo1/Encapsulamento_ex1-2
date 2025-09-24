package encapsulamento.objetoContaBancaria;

public class Produto {
	
	
        private String nome;
		private double preco;

		// Construtor
		public Produto(String nome, double preco) {
			this.nome = nome;
			this.preco = preco;
		}

		// Métodos getters
		public String getNome() {
			return nome;
		}

		public double getPreco() {
			return preco;
		}

		// Exibir informações
		public void exibirInformacoes() {
		}
	}

