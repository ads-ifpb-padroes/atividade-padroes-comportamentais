package br.edu.ifpb.ads.padroes.atv1;

import br.edu.ifpb.ads.padroes.atv1.Interesse.Interesse;

import java.util.LinkedList;
import java.util.List;

/**
 * Classe responsável por gerenciar o repositório de discos.
 *
 * Implementa o papel de Subject/Observable (Padrão Observer):
 * mantém uma lista de Interesse(s) e os notifica sempre que
 * um novo disco é adicionado.
 *
 * O canal de notificação de cada interessado é definido por ele
 * mesmo via CanalNotificacao (Padrão Strategy), eliminando o
 * acoplamento com tipos concretos de canal.
 */
public class RepositorioDiscos {

    private final List<Disco> discos = new LinkedList<>();
    private final List<Interesse> interesses = new LinkedList<>();
    private final ServicoNotificacao servicoNotificacao = new ServicoNotificacao();

    // --- Gerenciamento de discos ---

    public void addDisco(Disco disco) {
        discos.add(disco);
        notificar(disco);
    }

    public void removeDisco(Disco disco) {
        discos.remove(disco);
    }

    // --- Padrão Observer: gerenciamento de interessados ---

    public void addInteresse(Interesse interesse) {
        interesses.add(interesse);
    }

    public void removeInteresse(Interesse interesse) {
        interesses.remove(interesse);
    }

    // --- Notificação ---

    private void notificar(Disco disco) {
        for (Interesse interesse : interesses) {
            if (interesse.corresponde(disco)) {
                servicoNotificacao.enviarNotificacao(
                        interesse.getCanal(),
                        interesse.getMensagem(disco)
                );
            }
        }
    }

    // --- Buscas ---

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
}
