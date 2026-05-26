package br.edu.ifpb.ads.padroes.atv2;

/**
 * Elemento concreto: Serviço.
 * Imposto: 15% sobre o valor.
 */
public class Servico implements Item {

    private final String descricao;
    private final double valor;

    public Servico(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public String getDescricao() { return descricao; }

    @Override
    public double getValor() { return valor; }

    @Override
    public void aceitar(ItemVisitor visitor) {
        visitor.visitar(this);
    }
}
