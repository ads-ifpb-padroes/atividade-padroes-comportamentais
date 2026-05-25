package br.edu.ifpb.ads.padroes.atv1;

/**
 * Interface que representa um canal de notificação (Padrão Strategy).
 * Cada implementação define como a notificação é enviada.
 */
public interface CanalNotificacao {
    void enviar(String mensagem);
}
