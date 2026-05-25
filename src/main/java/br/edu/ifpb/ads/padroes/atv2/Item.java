package br.edu.ifpb.ads.padroes.atv2;

/**
 * Interface Element do padrão Visitor.
 * Todo item aceita um visitante.
 */
public interface Item {
    double getValor();
    void aceitar(ItemVisitor visitor);
}
