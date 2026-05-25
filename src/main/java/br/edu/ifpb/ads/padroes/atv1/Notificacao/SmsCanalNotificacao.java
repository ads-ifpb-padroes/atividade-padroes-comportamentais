package br.edu.ifpb.ads.padroes.atv1.Notificacao;

/**
 * Implementação do canal de notificação via SMS (Padrão Strategy).
 */
public class SmsCanalNotificacao implements CanalNotificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando SMS: " + mensagem);
    }
}
