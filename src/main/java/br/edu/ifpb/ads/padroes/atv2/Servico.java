package br.edu.ifpb.ads.padroes.atv2;

/**
 * Elemento concreto: Serviço.
 * Imposto: 15% sobre o valor.
 */
public class Servico implements Item {

    private final String nome;
    private final double valor;

    public Servico(String nome, double valor) {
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
