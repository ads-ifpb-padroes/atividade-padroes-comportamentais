package br.edu.ifpb.ads.padroes.atv1;

import br.edu.ifpb.ads.padroes.atv1.Interesse.InteresseArtista;
import br.edu.ifpb.ads.padroes.atv1.Interesse.InteresseGenero;
import br.edu.ifpb.ads.padroes.atv1.Interesse.InteresseTitulo;
import br.edu.ifpb.ads.padroes.atv1.Notificacao.CanalNotificacao;
import br.edu.ifpb.ads.padroes.atv1.Notificacao.EmailCanalNotificacao;
import br.edu.ifpb.ads.padroes.atv1.Notificacao.PushCanalNotificacao;
import br.edu.ifpb.ads.padroes.atv1.Notificacao.SmsCanalNotificacao;

/**
 * Classe de demonstração do sistema de notificação de discos.
 */
public class Main {

    public static void main(String[] args) {
        RepositorioDiscos repositorio = new RepositorioDiscos();

        // Canais disponíveis (Strategy)
        CanalNotificacao email = new EmailCanalNotificacao();
        CanalNotificacao sms   = new SmsCanalNotificacao();
        CanalNotificacao push  = new PushCanalNotificacao();

        // Usuário 1: quer ser notificado por EMAIL sobre discos do artista "Beatles"
        repositorio.addInteresse(new InteresseArtista("Beatles", email));

        // Usuário 2: quer ser notificado por SMS sobre discos do gênero "Rock"
        repositorio.addInteresse(new InteresseGenero("Rock", sms));

        // Usuário 3: quer ser notificado por PUSH sobre discos com título "Abbey"
        repositorio.addInteresse(new InteresseTitulo("Abbey", push));

        // Usuário 4: quer ser notificado por SMS sobre discos do gênero "Rock"
        //            (mesmo gênero que usuário 2, mas canal diferente — SMS também)
        repositorio.addInteresse(new InteresseGenero("Rock", email));

        System.out.println("=== Adicionando disco: Abbey Road - Beatles (Rock) ===");
        Disco disco1 = new Disco("Beatles", "Abbey Road", "Rock", 1969);
        repositorio.addDisco(disco1);

        System.out.println("\n=== Adicionando disco: Let It Be - Beatles (Pop) ===");
        Disco disco2 = new Disco("Beatles", "Let It Be", "Pop", 1970);
        repositorio.addDisco(disco2);

        System.out.println("\n=== Adicionando disco: Back in Black - AC/DC (Rock) ===");
        Disco disco3 = new Disco("AC/DC", "Back in Black", "Rock", 1980);
        repositorio.addDisco(disco3);
    }
}
