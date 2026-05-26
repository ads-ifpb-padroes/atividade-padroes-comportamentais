package br.edu.ifpb.ads.padroes.atv1.observer;

import br.edu.ifpb.ads.padroes.atv1.Disco;

/**
 * Interface Observer do padrão Observer (GoF).
 * Todo interessado em ser notificado sobre novos discos deve implementá-la.
 */
public interface DiscoObserver {
    void atualizar(Disco disco);
}
