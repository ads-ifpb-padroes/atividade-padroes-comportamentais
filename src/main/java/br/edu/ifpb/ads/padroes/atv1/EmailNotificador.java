package br.edu.ifpb.ads.padroes.atv1;

public class EmailNotificador implements Notificador {

    @Override
    public void notificar(String mensagem) {
        System.out.println("Enviando EMAIL: " + mensagem);
    }
}
