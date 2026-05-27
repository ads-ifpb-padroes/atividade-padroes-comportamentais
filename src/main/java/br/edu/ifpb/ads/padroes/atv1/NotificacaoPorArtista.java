package br.edu.ifpb.ads.padroes.atv1;

public class NotificacaoPorArtista implements InteressadoDisco {
    private String artista;
    private CanalNotificacao canal;

    public NotificacaoPorArtista(String artista, CanalNotificacao canal) {
        this.artista = artista;
        this.canal = canal;
    }

    @Override
    public void atualizar(Disco disco) {
        if (disco.getArtista().toLowerCase().contains(artista.toLowerCase())) {
            canal.enviar("Novo lançamento de disco do artista: " + disco.getArtista());
        }
    }
}
