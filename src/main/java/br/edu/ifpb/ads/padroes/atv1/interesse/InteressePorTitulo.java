package br.edu.ifpb.ads.padroes.atv1.interesse;

import br.edu.ifpb.ads.padroes.atv1.Disco;
import br.edu.ifpb.ads.padroes.atv1.canal.CanalNotificacao;

/**
 * Interesse concreto: notifica quando o título do disco contém o termo monitorado.
 */
public class InteressePorTitulo extends Interesse {

    private final String titulo;

    public InteressePorTitulo(String destinatario, CanalNotificacao canal, String titulo) {
        super(destinatario, canal);
        this.titulo = titulo;
    }

    @Override
    protected boolean temInteresse(Disco disco) {
        return disco.getTitulo().toLowerCase().contains(titulo.toLowerCase());
    }
}
