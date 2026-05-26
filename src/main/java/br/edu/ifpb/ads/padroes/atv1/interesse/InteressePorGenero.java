package br.edu.ifpb.ads.padroes.atv1.interesse;

import br.edu.ifpb.ads.padroes.atv1.Disco;
import br.edu.ifpb.ads.padroes.atv1.canal.CanalNotificacao;

/**
 * Interesse concreto: notifica quando o gênero do disco corresponde ao monitorado.
 */
public class InteressePorGenero extends Interesse {

    private final String genero;

    public InteressePorGenero(String destinatario, CanalNotificacao canal, String genero) {
        super(destinatario, canal);
        this.genero = genero;
    }

    @Override
    protected boolean temInteresse(Disco disco) {
        return disco.getGenero().toLowerCase().contains(genero.toLowerCase());
    }
}
