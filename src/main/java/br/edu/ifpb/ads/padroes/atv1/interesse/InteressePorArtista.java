package br.edu.ifpb.ads.padroes.atv1.interesse;

import br.edu.ifpb.ads.padroes.atv1.Disco;
import br.edu.ifpb.ads.padroes.atv1.canal.CanalNotificacao;

/**
 * Interesse concreto: notifica quando o artista do disco contém o termo monitorado.
 */
public class InteressePorArtista extends Interesse {

    private final String artista;

    public InteressePorArtista(String destinatario, CanalNotificacao canal, String artista) {
        super(destinatario, canal);
        this.artista = artista;
    }

    @Override
    protected boolean temInteresse(Disco disco) {
        return disco.getArtista().toLowerCase().contains(artista.toLowerCase());
    }
}
