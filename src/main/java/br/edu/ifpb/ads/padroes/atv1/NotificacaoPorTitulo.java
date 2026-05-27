package br.edu.ifpb.ads.padroes.atv1;

public class NotificacaoPorTitulo implements InteressadoDisco {
    private String titulo;
    private CanalNotificacao canal;

    public NotificacaoPorTitulo(String titulo, CanalNotificacao canal) {
        this.titulo = titulo;
        this.canal = canal;
    }

    @Override
    public void atualizar(Disco disco) {
        if (disco.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
            canal.enviar("Um novo disco foi adicionado: " + disco.getTitulo());
        }
    }
}
