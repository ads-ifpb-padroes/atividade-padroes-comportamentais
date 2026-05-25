package br.edu.ifpb.ads.padroes.atv2;

public class ImpressaoValoresVisitor implements Visitor {

    @Override
    public void visit(ProdutoFisico produto) {
        System.out.println("Produto: " + produto.getNome() + " - Valor: " + produto.getValor());
    }

    @Override
    public void visit(Servico servico) {
        System.out.println("Servico: " + servico.getDescricao() + " - Valor: " + servico.getValor());
    }
}
