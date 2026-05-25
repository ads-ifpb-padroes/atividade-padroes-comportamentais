package br.edu.ifpb.ads.padroes.atv1.Notificacao;

/**
 * Implementação do canal de notificação via Push Notification (Padrão Strategy).
 */
public class PushCanalNotificacao implements CanalNotificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando PUSH NOTIFICATION: " + mensagem);
    }
}
