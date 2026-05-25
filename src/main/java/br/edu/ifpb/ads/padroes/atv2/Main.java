package br.edu.ifpb.ads.padroes.atv2;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Item> itens = List.of(
                new ProdutoFisico("Notebook", 3000.00),
                new ProdutoFisico("Teclado", 200.00),
                new Servico("Consultoria", 1500.00),
                new Servico("Suporte Técnico", 800.00)
        );

        System.out.println("=== Relatório de Impostos ===");
        RelatorioImpostosVisitor relatorioImpostos = new RelatorioImpostosVisitor();
        itens.forEach(item -> item.aceitar(relatorioImpostos));
        System.out.printf("Total de impostos: R$ %.2f%n", relatorioImpostos.getTotalImpostos());

        System.out.println("\n=== Impressão de Valores ===");
        ImprimirValoresVisitor impressao = new ImprimirValoresVisitor();
        itens.forEach(item -> item.aceitar(impressao));
    }
}
