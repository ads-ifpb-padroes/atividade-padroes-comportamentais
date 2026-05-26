package br.edu.ifpb.ads.padroes.atv1;

import br.edu.ifpb.ads.padroes.atv1.observer.DiscoObserver;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Classe responsável por gerenciar o repositório de discos.
 * Permite buscar discos por título, artista, gênero e ano de lançamento.
 * Além disso, permite adicionar e remover discos do repositório.
 *
 * Atua como Subject (Observable) no padrão Observer:
 * mantém uma lista de DiscoObserver e os notifica a cada novo disco adicionado.
 *
 * Não conhece nenhum detalhe de canal nem de critério de interesse —
 * essas responsabilidades pertencem aos observers (princípio SRP).
 */
public class RepositorioDiscos {

    private final List<Disco> discos = new LinkedList<>();
    private final List<DiscoObserver> observers = new ArrayList<>();

    // ── Gerenciamento de observers ────────────────────────────────────────────

    public void adicionarObserver(DiscoObserver observer) {
        observers.add(observer);
    }

    public void removerObserver(DiscoObserver observer) {
        observers.remove(observer);
    }

    // ── Operações do repositório ──────────────────────────────────────────────

    public void addDisco(Disco disco) {
        discos.add(disco);
        notificarObservers(disco);
    }

    public void removeDisco(Disco disco) {
        discos.remove(disco);
    }

    public List<Disco> buscarDiscos(String titulo) {
        return discos.stream()
                .filter(d -> d.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .toList();
    }

    public List<Disco> buscarDiscosPorArtista(String artista) {
        return discos.stream()
                .filter(d -> d.getArtista().toLowerCase().contains(artista.toLowerCase()))
                .toList();
    }

    public List<Disco> buscarDiscosPorGenero(String genero) {
        return discos.stream()
                .filter(d -> d.getGenero().toLowerCase().contains(genero.toLowerCase()))
                .toList();
    }

    public List<Disco> buscarDiscosPorAno(int ano) {
        return discos.stream()
                .filter(d -> d.getAnoLancamento() == ano)
                .toList();
    }

    // ── Notificação interna ───────────────────────────────────────────────────

    private void notificarObservers(Disco disco) {
        for (DiscoObserver observer : observers) {
            observer.atualizar(disco);
        }
    }
}
