package br.edu.ifpb.ads.padroes.atv1;

/**
 * @deprecated Classe mantida apenas para referência histórica.
 * O envio de notificações foi extraído para as implementações de
 * {@link br.edu.ifpb.ads.padroes.atv1.canal.CanalNotificacao}
 * (CanalEmail, CanalSMS, CanalPushNotification) seguindo o padrão Strategy.
 *
 * O código original violava o Princípio Aberto/Fechado (OCP) pois
 * qualquer novo canal exigia modificação direta desta classe via switch/case.
 */
@Deprecated
public class ServicoNotificacao {

    public void enviarNotificacao(String canal, String message) {
        switch (canal.toLowerCase()) {
            case "email" -> System.out.println("Enviando EMAIL: " + message);
            case "sms"   -> System.out.println("Enviando SMS: " + message);
            case "push"  -> System.out.println("Enviando PUSH NOTIFICATION: " + message);
            default      -> System.out.println("Canal de notificação desconhecido.");
        }
    }
}
