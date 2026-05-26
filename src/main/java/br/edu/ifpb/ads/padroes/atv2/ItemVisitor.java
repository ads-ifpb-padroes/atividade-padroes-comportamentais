package br.edu.ifpb.ads.padroes.atv2;

/**
 * Interface Visitor do padrão Visitor.
 * Define uma operação para cada tipo concreto de Item.
 * Para adicionar um novo tipo de item, basta adicionar um novo método aqui
 * e implementá-lo em todos os visitors existentes.
 */
public interface ItemVisitor {
    void visitar(ProdutoFisico produto);
    void visitar(Servico servico);
}
