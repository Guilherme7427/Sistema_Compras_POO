package Sistema_De_Compras.Applications;

import Sistema_De_Compras.Entities.Carrinho;
import Sistema_De_Compras.Entities.Cliente;

import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);
    Carrinho carrinho = new Carrinho(0.0, 1000);

    public void menuPrincipal() {
        try {
            System.out.print("Quantos produtos deseja adicionar? ");
            int qtd = sc.nextInt();

            for (int i = 0; i < qtd; i++) {
                System.out.print("Preço do produto " + (i + 1) + ": ");
                carrinho.adicionarProduto(sc.nextDouble());
            }

            sc.nextLine(); // Limpa o buffer do teclado antes de ler a String do CPF
            System.out.print("Informe seu CPF: ");
            String cpf = sc.nextLine();

            Cliente clienteLogado = Cliente.verificarCliente(cpf);
            if (clienteLogado != null) {
                // AJUSTADO: Usando o método que criamos na classe Cliente
                System.out.println("Cliente: " + clienteLogado.getNomes());

                if (clienteLogado.PagamentoAutorizado()) {
                    double frete = carrinho.calcularFrete();

                    System.out.println("Valor Produtos: R$ " + carrinho.getValorTotal());
                    System.out.println("Frete: R$ " + (frete == 0 ? "Grátis" : frete));
                    System.out.println("Total: R$ " + carrinho.calcularValorFinal());

                    // AJUSTADO: Usando métodos para o cálculo do pedido
                    int numPedido = carrinho.getIdPedidoBase();

                    System.out.println("Número do pedido: #" + numPedido);
                    // AJUSTADO: Usando o método de endereço do Cliente
                    System.out.println("Enviando para: " + clienteLogado.getEnderecos());
                    System.out.println("Compra realizada com sucesso.");
                } else {
                    System.out.println("Pagamento não autorizado.");
                    System.out.println("Pedido encerrado.");
                }
            } else {
                System.out.println("CPF não encontrado!");
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}