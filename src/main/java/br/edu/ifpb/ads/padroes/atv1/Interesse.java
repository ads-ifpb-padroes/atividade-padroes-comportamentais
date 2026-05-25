package br.edu.ifpb.ads.padroes.atv1;

public class Interesse {

    private TipoInteresse tipo;
    private String criterio;
    private Notificador notificador;

    public Interesse(TipoInteresse tipo, String criterio, Notificador notificador) {
        this.tipo = tipo;
        this.criterio = criterio;
        this.notificador = notificador;
    }

    public TipoInteresse getTipo() {
        return tipo;
    }

    public String getCriterio() {
        return criterio;
    }

    public Notificador getNotificador() {
        return notificador;
    }

}
