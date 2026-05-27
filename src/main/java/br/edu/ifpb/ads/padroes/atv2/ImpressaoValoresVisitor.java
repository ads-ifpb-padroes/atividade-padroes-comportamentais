package br.edu.ifpb.ads.padroes.atv2;

public class ImpressaoValoresVisitor implements Visitor {
    @Override
    public void visit(ProdutoFisico produto) {
        System.out.printf(
                "Item [Produto Físico]: %s custa R$ %.2f%n",
                produto.getNome(), produto.getValor()
        );
    }

    @Override
    public void visit(Servico servico) {
        System.out.printf(
                "Item [Serviço]: %s custa R$ %.2f%n",
                servico.getNome(), servico.getValor()
        );
    }
}
