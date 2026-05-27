package br.edu.ifpb.ads.padroes.atv2;

/**
 * Classe que aplica as regras de negócio.
 * Produtos físicos pagam 10% de imposto.
 * Serviços pagam 15% de imposto.
 */
public class RelatorioImpostoVisitor implements Visitor {
    // Iniciando o valor de impostos a pagar sendo 0
    private double valorImpostos = 0;

    @Override
    public void visit(ProdutoFisico produto) {
        double imposto = produto.getValor() * 0.10;
        valorImpostos += imposto;

        System.out.printf(
                "Produto Físico: %s | Valor base: R$ %.2f | Imposto (10%%): R$ %.2f%n",
                produto.getNome(), produto.getValor(), imposto
        );
    }

    @Override
    public void visit(Servico servico) {
        double imposto = servico.getValor() * 0.15;
        valorImpostos += imposto;

        System.out.printf(
                "Serviço: %s | Valor base: R$ %.2f | Imposto (15%%): R$ %.2f%n",
                servico.getNome(), servico.getValor(), imposto
        );
    }

    public double getValorImpostos() {
        return valorImpostos;
    }
}
