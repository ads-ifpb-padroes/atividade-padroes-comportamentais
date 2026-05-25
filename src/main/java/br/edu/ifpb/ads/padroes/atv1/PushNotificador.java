package br.edu.ifpb.ads.padroes.atv1;

public class PushNotificador implements Notificador {

    @Override
    public void notificar(String mensagem) {
        System.out.println("Enviando PUSH NOTIFICATION: " + mensagem);
    }
}
