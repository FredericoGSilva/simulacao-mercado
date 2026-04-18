import java.util.Scanner;

public class Cliente {

    private String nome;
    private double saldoCartao;
    private double dinheiroDisponivel;
    private boolean compraRealizada;

    public Cliente(String nome, double saldoCartao, double dinheiroDisponivel) {
        this.nome = nome;
        this.saldoCartao = saldoCartao;
        this.dinheiroDisponivel = dinheiroDisponivel;
        this.compraRealizada = false;
    }

    public void comprarRealizada(String[] alimentos, double[] precos, int totalItens) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println(" BEM-VINDO, "+nome.toUpperCase()+" !");
        System.out.println("========================================");

        // Exibe cardápio e preços
        System.out.println("Alimentos disponíveis:\n");
        for (int i = 0; i < totalItens; i++) {
            System.out.printf(" %d. %-15s R$ %2f%n", (i + 1), alimentos[i], precos[i]);
        }

        // Entrada de dados
        int opcaoAlimento = 0;
        while (opcaoAlimento < 1 || opcaoAlimento > totalItens) {
            System.out.print("\nDigite o número do alimento desejado: ");
            opcaoAlimento = scanner.nextInt();
            if (opcaoAlimento == 1 || opcaoAlimento == totalItens) {
                break;
            } else {
                System.out.println("✘ Opção inválida! Encerrando.");
            }
        }

        String alimentoEscolhido = alimentos[opcaoAlimento - 1];
        double precoAlimento = precos[opcaoAlimento - 1];

        System.out.println("\n Você escolheu: "+alimentoEscolhido);
        System.out.printf("\n Preço: R$ %.2f%n", precoAlimento);

        // SWITCHC-CASE - forma de pagamento
        System.out.println("\nForma de pagamento: ");
        System.out.println("1 - Dinheiro");
        System.out.println("2 - Cartão");
        System.out.print("Escolha: ");

        int formaDePagamento = scanner.nextInt();

        switch (formaDePagamento) {

            case 1: // Dinheiro

                System.out.println("\nPagamento em Dinheiro");

                if (dinheiroDisponivel >= precoAlimento) {
                    double troco = dinheiroDisponivel - precoAlimento;
                    String msmTroco = troco > 0 ? String.format("Troco: R$ %.2f", troco) : "Sem troco";
                    System.out.println("✔ Pagamento confirmado!");
                    System.out.println(msmTroco);
                    compraRealizada = true;
                } else {
                    System.out.println("✘ Dinheiro insuficiente.");
                    System.out.printf("Faltam: R$ %.2f%n", precoAlimento - dinheiroDisponivel);
                }
                break;

            case 2: // Cartão

                System.out.println("\n--- Pagamento em Cartão ---");

                // Aplicar opção de desconto

                if (saldoCartao >= precoAlimento && !compraRealizada) {
                    System.out.println("✔ Cartão aprovado!");
                    compraRealizada = true;
                } else {
                    System.out.println("✘ Saldo no cartão insuficiente.");
                }
                break;

            default:
                System.out.println("✘ Forma de pagamento inválida.");
        }

        String resultado = compraRealizada ? "Compra finalizada com sucesso!" : "Compra não concluída.";
        System.out.println("\n "+resultado);
        System.out.println("========================================\n");
    }

}
