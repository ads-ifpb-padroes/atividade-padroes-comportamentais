package br.edu.ifpb.ads.padroes.atv2;

/**
 * Visitor concreto: gera o relatório de impostos.
 * ProdutoFisico -> 10% de imposto
 * Servico       -> 15% de imposto
 */
public class RelatorioImpostosVisitor implements ItemVisitor {

    private static final double TAXA_PRODUTO = 0.10;
    private static final double TAXA_SERVICO = 0.15;

    @Override
    public void visitar(ProdutoFisico produto) {
        double imposto = produto.getValor() * TAXA_PRODUTO;
        System.out.printf("[IMPOSTO] Produto Físico '%s' | Valor: R$ %.2f | Imposto (10%%): R$ %.2f%n",
                produto.getNome(), produto.getValor(), imposto);
    }

    @Override
    public void visitar(Servico servico) {
        double imposto = servico.getValor() * TAXA_SERVICO;
        System.out.printf("[IMPOSTO] Serviço '%s' | Valor: R$ %.2f | Imposto (15%%): R$ %.2f%n",
                servico.getDescricao(), servico.getValor(), imposto);
    }
}
