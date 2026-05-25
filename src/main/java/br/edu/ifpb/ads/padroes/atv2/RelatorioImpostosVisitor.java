package br.edu.ifpb.ads.padroes.atv2;

public class RelatorioImpostosVisitor implements Visitor {

    private double totalImpostos = 0.0;

    @Override
    public void visit(ProdutoFisico produto) {
        double imposto = produto.getValor() * 0.10; // 10%
        totalImpostos += imposto;
    }

    @Override
    public void visit(Servico servico) {
        double imposto = servico.getValor() * 0.15; // 15%
        totalImpostos += imposto;
    }

    public double getTotalImpostos() {
        return totalImpostos;
    }
}
