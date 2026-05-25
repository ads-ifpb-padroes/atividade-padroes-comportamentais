package br.edu.ifpb.ads.padroes.atv1.Interesse;

import br.edu.ifpb.ads.padroes.atv1.Disco;
import br.edu.ifpb.ads.padroes.atv1.Notificacao.CanalNotificacao;

/**
 * Interesse em discos de um artista específico (Observer concreto).
 */
public class InteresseArtista implements Interesse {

    private final String artista;
    private final CanalNotificacao canal;

    public InteresseArtista(String artista, CanalNotificacao canal) {
        this.artista = artista;
        this.canal = canal;
    }

    @Override
    public boolean corresponde(Disco disco) {
        return disco.getArtista().toLowerCase().contains(artista.toLowerCase());
    }

    @Override
    public CanalNotificacao getCanal() {
        return canal;
    }

    @Override
    public String getMensagem(Disco disco) {
        return "Novo disco do artista de interesse: " + disco.getArtista()
                + " - " + disco.getTitulo();
    }
}
