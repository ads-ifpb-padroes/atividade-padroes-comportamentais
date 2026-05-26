package br.edu.ifpb.ads.padroes.atv1.canal;

import br.edu.ifpb.ads.padroes.atv1.Disco;

/**
 * Interface que representa o contrato de um canal de notificação.
 * Padrão Strategy: permite trocar o algoritmo de envio de notificação
 * sem modificar o código que o utiliza.
 * Novos canais podem ser adicionados sem alterar nenhuma classe existente
 * (Princípio Aberto/Fechado).
 */
public interface CanalNotificacao {
    void enviar(String destinatario, Disco disco, String mensagem);
}
