package br.edu.ifpb.ads.padroes.atv2;

/**
 * Interface Visitor.
 * Define uma operação para cada tipo concreto de Item.
 */
public interface ItemVisitor {
    void visitar(ProdutoFisico produto);
    void visitar(Servico servico);
}
