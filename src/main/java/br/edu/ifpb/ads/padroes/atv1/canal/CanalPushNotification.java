package br.edu.ifpb.ads.padroes.atv1.canal;

import br.edu.ifpb.ads.padroes.atv1.Disco;

/**
 * Estratégia concreta: envia a notificação por Push Notification.
 */
public class CanalPushNotification implements CanalNotificacao {
    @Override
    public void enviar(String destinatario, Disco disco, String mensagem) {
        System.out.println("[PUSH] Para: " + destinatario + " | " + mensagem);
    }
}
