package br.edu.ifpb.ads.padroes.atv2;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Criando a lista de itens da empresa (estrutura de dados)
        List<Item> itens = List.of(
                new ProdutoFisico("Notebook Dell", 4500.00),
                new ProdutoFisico("Teclado Mecânico", 350.00),
                new Servico("Consultoria de Software", 5000.00),
                new Servico("Manutenção de Servidores", 1200.00)
        );

        System.out.println("==================================================");
        System.out.println("   EXECUTANDO VISITOR: IMPRESSÃO DE VALORES   ");
        System.out.println("==================================================");
        ImpressaoValoresVisitor impressor = new ImpressaoValoresVisitor();
        itens.forEach(item -> item.accept(impressor));

        System.out.println("\n==================================================");
        System.out.println("   EXECUTANDO VISITOR: RELATÓRIO DE IMPOSTOS  ");
        System.out.println("==================================================");
        RelatorioImpostoVisitor calculadorImposto = new RelatorioImpostoVisitor();
        itens.forEach(item -> item.accept(calculadorImposto));

        System.out.println("--------------------------------------------------");
        System.out.printf("TOTAL DE IMPOSTOS A RECOLHER: R$ %.2f%n", calculadorImposto.getValorImpostos());
        System.out.println("==================================================");
    }
}