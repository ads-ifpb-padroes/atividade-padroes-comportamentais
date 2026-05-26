package br.edu.ifpb.ads.padroes.atv2;

/**
 * Interface Element do padrão Visitor.
 * Todo item que aceita um visitor deve implementá-la.
 */
public interface Item {
    double getValor();
    void aceitar(ItemVisitor visitor);
}
