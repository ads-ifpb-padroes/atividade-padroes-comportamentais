package br.edu.ifpb.ads.padroes.atv2;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Item> itens = List.of(
            new ProdutoFisico("Notebook", 3000.00),
            new Servico("Consultoria", 1500.00),
            new ProdutoFisico("Monitor", 800.00),
            new Servico("Suporte Técnico", 500.00)
        );

        System.out.println("=== Relatório de Valores ===");
        ItemVisitor imprimirValores = new ImprimirValoresVisitor();
        itens.forEach(item -> item.aceitar(imprimirValores));

        System.out.println("\n=== Relatório de Impostos ===");
        ItemVisitor relatorioImpostos = new RelatorioImpostosVisitor();
        itens.forEach(item -> item.aceitar(relatorioImpostos));
    }
}
