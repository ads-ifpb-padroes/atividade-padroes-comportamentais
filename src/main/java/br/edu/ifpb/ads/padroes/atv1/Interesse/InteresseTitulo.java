package br.edu.ifpb.ads.padroes.atv1.Interesse;

import br.edu.ifpb.ads.padroes.atv1.Disco;
import br.edu.ifpb.ads.padroes.atv1.Notificacao.CanalNotificacao;

/**
 * Interesse em discos de um título específico (Observer concreto).
 */
public class InteresseTitulo implements Interesse {

    private final String titulo;
    private final CanalNotificacao canal;

    public InteresseTitulo(String titulo, CanalNotificacao canal) {
        this.titulo = titulo;
        this.canal = canal;
    }

    @Override
    public boolean corresponde(Disco disco) {
        return disco.getTitulo().toLowerCase().contains(titulo.toLowerCase());
    }

    @Override
    public CanalNotificacao getCanal() {
        return canal;
    }

    @Override
    public String getMensagem(Disco disco) {
        return "Novo disco com título de interesse adicionado: " + disco.getTitulo()
                + " - " + disco.getArtista();
    }
}
