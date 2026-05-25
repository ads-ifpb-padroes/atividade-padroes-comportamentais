package br.edu.ifpb.ads.padroes.atv2;

/**
 * Visitor concreto: Impressão de Valores.
 * Apenas imprime o valor de cada item, sem calcular impostos.
 */
public class ImprimirValoresVisitor implements ItemVisitor {

    @Override
    public void visitar(ProdutoFisico produto) {
        System.out.printf("[Produto Físico] %s | Valor: R$ %.2f%n",
                produto.getNome(), produto.getValor());
    }

    @Override
    public void visitar(Servico servico) {
        System.out.printf("[Serviço]        %s | Valor: R$ %.2f%n",
                servico.getNome(), servico.getValor());
    }
}
