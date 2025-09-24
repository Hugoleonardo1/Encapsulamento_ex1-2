package encapsulamento.objetoContaBancaria;

public class PrincipalProduto {

	public static void main(String[] args) {

				Produto produto = new Produto("HUGO", 19.99);

				System.out.println(produto.getNome());
				System.out.println(produto.getPreco());

				produto.exibirInformacoes();
			}
		}
