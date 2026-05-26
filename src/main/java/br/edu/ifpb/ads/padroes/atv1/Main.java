package br.edu.ifpb.ads.padroes.atv1;

import br.edu.ifpb.ads.padroes.atv1.canal.CanalEmail;
import br.edu.ifpb.ads.padroes.atv1.canal.CanalPushNotification;
import br.edu.ifpb.ads.padroes.atv1.canal.CanalSMS;
import br.edu.ifpb.ads.padroes.atv1.interesse.InteressePorArtista;
import br.edu.ifpb.ads.padroes.atv1.interesse.InteressePorGenero;
import br.edu.ifpb.ads.padroes.atv1.interesse.InteressePorTitulo;

public class Main {

    public static void main(String[] args) {

        RepositorioDiscos repositorio = new RepositorioDiscos();

        // Ana quer SMS quando qualquer disco de "The Beatles" chegar
        repositorio.adicionarObserver(
            new InteressePorArtista("ana@cel.com", new CanalSMS(), "The Beatles")
        );

        // Bruno quer e-mail para qualquer disco do gênero "Rock"
        repositorio.adicionarObserver(
            new InteressePorGenero("bruno@email.com", new CanalEmail(), "Rock")
        );

        // Carlos quer Push Notification especificamente para "Abbey Road"
        repositorio.adicionarObserver(
            new InteressePorTitulo("carlos-device", new CanalPushNotification(), "Abbey Road")
        );

        // Diana também quer SMS sobre Rock (mesmo critério de Bruno, canal diferente)
        repositorio.adicionarObserver(
            new InteressePorGenero("diana@cel.com", new CanalSMS(), "Rock")
        );

        System.out.println("=== Adicionando: Abbey Road - The Beatles [Rock] (1969) ===");
        repositorio.addDisco(new Disco("The Beatles", "Abbey Road", "Rock", 1969));

        System.out.println("\n=== Adicionando: Random Access Memories - Daft Punk [Electronic] (2013) ===");
        repositorio.addDisco(new Disco("Daft Punk", "Random Access Memories", "Electronic", 2013));

        System.out.println("\n=== Adicionando: Back in Black - AC/DC [Rock] (1980) ===");
        repositorio.addDisco(new Disco("AC/DC", "Back in Black", "Rock", 1980));
    }
}
