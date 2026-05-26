package br.edu.ifpb.ads.padroes.atv1.interesse;

import br.edu.ifpb.ads.padroes.atv1.Disco;
import br.edu.ifpb.ads.padroes.atv1.canal.CanalNotificacao;
import br.edu.ifpb.ads.padroes.atv1.observer.DiscoObserver;

/**
 * Classe abstrata que representa um interesse de um usuário em discos.
 *
 * Atua como Observer: recebe a notificação do RepositorioDiscos (Subject)
 * e decide se o disco é de interesse via método template temInteresse().
 *
 * Delega o envio ao CanalNotificacao (padrão Strategy), permitindo que
 * um mesmo tipo de interesse seja notificado por canais diferentes
 * sem qualquer mudança nesta hierarquia.
 */
public abstract class Interesse implements DiscoObserver {

    protected final String destinatario;
    protected final CanalNotificacao canal;

    public Interesse(String destinatario, CanalNotificacao canal) {
        this.destinatario = destinatario;
        this.canal = canal;
    }

    /**
     * Método template: subclasses definem o critério de interesse.
     */
    protected abstract boolean temInteresse(Disco disco);

    /**
     * Constrói a mensagem de notificação. Pode ser sobrescrito pelas subclasses.
     */
    protected String construirMensagem(Disco disco) {
        return "Novo disco adicionado: " + disco.getTitulo()
                + " - " + disco.getArtista()
                + " [" + disco.getGenero() + "] (" + disco.getAnoLancamento() + ")";
    }

    @Override
    public void atualizar(Disco disco) {
        if (temInteresse(disco)) {
            canal.enviar(destinatario, disco, construirMensagem(disco));
        }
    }
}
