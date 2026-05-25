package br.edu.ifpb.ads.padroes.atv2;

/**
 * Elemento concreto: Produto Físico.
 * Imposto: 10% sobre o valor.
 */
public class ProdutoFisico implements Item {

    private final String nome;
    private final double valor;

    public ProdutoFisico(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getNome() { return nome; }

    @Override
    public double getValor() { return valor; }

    @Override
    public void aceitar(ItemVisitor visitor) {
        visitor.visitar(this);
    }
}
