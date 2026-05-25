package br.edu.ifpb.ads.padroes.atv1.Interesse;


import br.edu.ifpb.ads.padroes.atv1.Disco;
import br.edu.ifpb.ads.padroes.atv1.Notificacao.CanalNotificacao;

/**
 * Interface que representa um interessado (Observer) no padrão Observer.
 * Cada Interesse possui um critério de match e um canal preferido de notificação.
 */
public interface Interesse {
    /**
     * Verifica se o disco recém-adicionado corresponde ao interesse.
     */
    boolean corresponde(Disco disco);

    /**
     * Retorna o canal de notificação preferido deste interessado.
     */
    CanalNotificacao getCanal();

    /**
     * Retorna a mensagem a ser enviada quando o disco corresponde.
     */
    String getMensagem(Disco disco);
}
