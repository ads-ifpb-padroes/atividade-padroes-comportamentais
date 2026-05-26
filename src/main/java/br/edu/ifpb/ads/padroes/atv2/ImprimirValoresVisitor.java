package br.edu.ifpb.ads.padroes.atv2;

/**
 * Visitor concreto: apenas imprime os valores dos itens.
 */
public class ImprimirValoresVisitor implements ItemVisitor {

    @Override
    public void visitar(ProdutoFisico produto) {
        System.out.printf("[VALOR] Produto Físico '%s': R$ %.2f%n",
                produto.getNome(), produto.getValor());
    }

    @Override
    public void visitar(Servico servico) {
        System.out.printf("[VALOR] Serviço '%s': R$ %.2f%n",
                servico.getDescricao(), servico.getValor());
    }
}
