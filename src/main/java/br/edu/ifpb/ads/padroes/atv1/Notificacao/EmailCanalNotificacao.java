package br.edu.ifpb.ads.padroes.atv1.Notificacao;

/**
 * Implementação do canal de notificação via Email (Padrão Strategy).
 */
public class EmailCanalNotificacao implements CanalNotificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando EMAIL: " + mensagem);
    }
}
