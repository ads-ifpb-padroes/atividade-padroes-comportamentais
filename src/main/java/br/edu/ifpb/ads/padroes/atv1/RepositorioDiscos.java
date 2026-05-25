package br.edu.ifpb.ads.padroes.atv1;

import java.util.LinkedList;
import java.util.List;

/**
 * Classe responsável por gerenciar o repositório de discos.
 * Ela permite buscar discos por título, artista, gênero e ano de lançamento.
 * Além disso, permite adicionar e remover discos do repositório.
 */
public class RepositorioDiscos {

    private List<Disco> discos = new LinkedList<>();
    private List<Interesse> inscritos = new LinkedList<>();

    public List<Disco> buscarDiscos(String titulo) {
        return discos.stream().filter(d -> d.getTitulo().toLowerCase()
                .contains(titulo.toLowerCase())).toList();
    }

    public List<Disco> buscarDiscosPorArtista(String artista) {
        return discos.stream().filter(d -> d.getArtista().toLowerCase()
                .contains(artista.toLowerCase())).toList();
    }

    public List<Disco> buscarDiscosPorGenero(String genero) {
        return discos.stream().filter(d -> d.getGenero().toLowerCase()
                .contains(genero.toLowerCase())).toList();
    }

    public List<Disco> buscarDiscosPorAno(int ano) {
        return discos.stream().filter(d -> d.getAnoLancamento() == ano).toList();
    }

    public void addDisco(Disco disco) {
        discos.add(disco);
        notificar(disco);
    }

    public void removeDisco(Disco disco) {
        discos.remove(disco);
    }

    public void inscrever(Interesse interesse) {
        inscritos.add(interesse);
    }

    public void removerInscricao(Interesse interesse) {
        inscritos.remove(interesse);
    }

    private void notificar(Disco disco) {
        for (Interesse i : inscritos) {
            boolean corresponde = switch (i.getTipo()) {
                case TITULO -> disco.getTitulo().contains(i.getCriterio());
                case ARTISTA -> disco.getArtista().contains(i.getCriterio());
                case GENERO -> disco.getGenero().contains(i.getCriterio());
            };

            if (corresponde) {
                String mensagem = switch (i.getTipo()) {
                    case TITULO -> "Novo disco adicionado: " + disco.getTitulo();
                    case ARTISTA -> "Novo disco do artista: " + disco.getArtista();
                    case GENERO -> "Novo disco do gênero: " + disco.getGenero();
                };
                i.getNotificador().notificar(mensagem);
            }
        }
    }

}
