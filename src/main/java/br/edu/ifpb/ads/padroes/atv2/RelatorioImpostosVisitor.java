package br.edu.ifpb.ads.padroes.atv2;

/**
 * Visitor concreto: Relatório de Impostos.
 * Calcula e exibe o imposto de cada item:
 *   - ProdutoFisico: 10%
 *   - Servico: 15%
 */
public class RelatorioImpostosVisitor implements ItemVisitor {

    private static final double IMPOSTO_PRODUTO = 0.10;
    private static final double IMPOSTO_SERVICO = 0.15;

    private double totalImpostos = 0.0;

    @Override
    public void visitar(ProdutoFisico produto) {
        double imposto = produto.getValor() * IMPOSTO_PRODUTO;
        totalImpostos += imposto;
        System.out.printf("[Produto Físico] %s | Valor: R$ %.2f | Imposto (10%%): R$ %.2f%n",
                produto.getNome(), produto.getValor(), imposto);
    }

    @Override
    public void visitar(Servico servico) {
        double imposto = servico.getValor() * IMPOSTO_SERVICO;
        totalImpostos += imposto;
        System.out.printf("[Serviço]        %s | Valor: R$ %.2f | Imposto (15%%): R$ %.2f%n",
                servico.getNome(), servico.getValor(), imposto);
    }

    public double getTotalImpostos() { return totalImpostos; }
}
