package br.edu.ifpb.ads.padroes.atv1;

public class NotificacaoPorGenero implements InteressadoDisco {
    private String genero;
    private CanalNotificacao canal;

    public NotificacaoPorGenero(String generoInteresse, CanalNotificacao canal) {
        this.genero = generoInteresse;
        this.canal = canal;
    }

    @Override
    public void atualizar(Disco disco) {
        if (disco.getGenero().toLowerCase().contains(genero.toLowerCase())) {
            canal.enviar("Novo lançamento de disco do gênero: " + disco.getGenero());
        }
    }
}