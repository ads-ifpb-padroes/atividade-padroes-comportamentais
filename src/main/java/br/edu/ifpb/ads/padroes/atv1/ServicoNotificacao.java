package br.edu.ifpb.ads.padroes.atv1;

import br.edu.ifpb.ads.padroes.atv1.Notificacao.CanalNotificacao;

/**
 * Serviço de notificação que delega o envio ao canal fornecido.
 * Não conhece os detalhes de cada canal — isso é responsabilidade
 * das implementações de CanalNotificacao (Padrão Strategy).
 */
public class ServicoNotificacao {

    public void enviarNotificacao(CanalNotificacao canal, String mensagem) {
        canal.enviar(mensagem);
    }
}
