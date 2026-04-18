import java.util.Scanner;

public class Funcionario {

    private final String nome;
    private int totalItens;
    private boolean sistemaAtivo;
    private final String[] alimentos;
    private final double[] precos;

    private static final int MAX_ITENS = 5;

    public Funcionario(String nome) {
        this.nome = nome;
        this.totalItens = 0;
        if (nome != null && !nome.isBlank()) {
            this.sistemaAtivo = true;
        } else {
            throw new IllegalArgumentException("Nome inválido");
        }
        this.alimentos = new String[MAX_ITENS];
        this.precos = new double[MAX_ITENS];
    }

    public void cadastrarAlimentos() {

        Scanner scan = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("        SISTEMA DO MERCADO");
        System.out.println("==================================");
        System.out.println("Funcionário: "+nome);
        System.out.println("Sistema ativo: "+sistemaAtivo);
        System.out.println("Cadastre até "+MAX_ITENS+" alimentos.");
        System.out.println("==================================\n");

        // Dar nome ao alimento ou pede para sair.
        while(totalItens < MAX_ITENS) {
            System.out.println("--- Alimento "+(totalItens + 1)+" ---");
            System.out.print("Nome (ou sair para finalizar): ");
            String nomeAlimento = scan.nextLine();

            if (nomeAlimento.equalsIgnoreCase("sair")) {
                break;
            }

            System.out.print("Preço (R$): ");
            double preco = scan.nextDouble();
            scan.nextLine();

            // Adiciona alimento e preços nos Arrays
            if (preco > 0) {
                alimentos[totalItens] = nomeAlimento;
                precos[totalItens] = preco;
                totalItens++;
                System.out.println("✔ Cadastrado com sucesso!\n");
            } else {
                System.out.println("✘ Preço inválido! Deve ser maior que zero.\n");
            }
        }

        // Somar os preços dos alimentos cadastrados, percorrer o arraus precos para obeter o valor total.
        double valorTotal = 0;
        for (int i = 0; i < totalItens; i++) {
            valorTotal += precos[i];
        }

        double precoMedio = valorTotal / totalItens;

        // Exibir mensagem conforme a quantidade cadastrada.
        String statusEstoque = totalItens == MAX_ITENS ? "Estoque cheio" : "Estoque com espaço";

        System.out.println("\n============ RESUMO DO CADASTRO ================");
        System.out.println("Itens Cadastrados: "+totalItens);
        System.out.println("Valor Total: "+valorTotal);

        if (precoMedio > 0) {
            System.out.println("Preço médio: "+precoMedio);
        } else {
            System.out.println("Preço médio: "+0);
        }

        System.out.println("Status: "+statusEstoque);
        System.out.println("========================================\n");
    }

    public String[] getAlimentos() { return alimentos; }
    public double[] getPrecos() { return precos; }
    public int getTotalItens() { return totalItens; }

}
