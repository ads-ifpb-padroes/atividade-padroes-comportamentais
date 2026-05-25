package br.edu.ifpb.ads.padroes.atv1.Interesse;

import br.edu.ifpb.ads.padroes.atv1.Disco;
import br.edu.ifpb.ads.padroes.atv1.Notificacao.CanalNotificacao;

/**
 * Interesse em discos de um gênero específico (Observer concreto).
 */
public class InteresseGenero implements Interesse {

    private final String genero;
    private final CanalNotificacao canal;

    public InteresseGenero(String genero, CanalNotificacao canal) {
        this.genero = genero;
        this.canal = canal;
    }

    @Override
    public boolean corresponde(Disco disco) {
        return disco.getGenero().toLowerCase().contains(genero.toLowerCase());
    }

    @Override
    public CanalNotificacao getCanal() {
        return canal;
    }

    @Override
    public String getMensagem(Disco disco) {
        return "Novo disco do gênero de interesse: " + disco.getGenero()
                + " - " + disco.getTitulo() + " (" + disco.getArtista() + ")";
    }
}
