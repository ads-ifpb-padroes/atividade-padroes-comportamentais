package br.edu.ifpb.ads.padroes.atv1;

public class Main {
    public static void main(String[] args) {
        // Inicializando o repositório
        RepositorioDiscos repositorio = new RepositorioDiscos();

        // Inicializando as formas de envio
        CanalNotificacao email = new EmailNotificacao();
        CanalNotificacao sms = new SmsNotificacao();
        CanalNotificacao push = new PushNotificacao();

        // Criando os observadores (regra de interesse e o canal de envio de notificações)
            // João quer receber um E-mail sempre que lançar algo do Iron Maiden
            InteressadoDisco observadorJoao = new NotificacaoPorArtista("Iron Maiden", email);

            // Maria quer receber um SMS sempre que chegar um disco de Rock
            InteressadoDisco observadorMaria = new NotificacaoPorGenero("Rock", sms);

            // Carlos quer um Push Notification se o título do disco contiver "Dark Side"
            InteressadoDisco observadorCarlos = new NotificacaoPorTitulo("Dark Side", push);

        // Registrando os observadores no repositório
        repositorio.registrarObservador(observadorJoao);
        repositorio.registrarObservador(observadorMaria);
        repositorio.registrarObservador(observadorCarlos);

        System.out.println("==================================================");
        System.out.println("      SIMULANDO A ADIÇÃO DE NOVOS DISCOS         ");
        System.out.println("==================================================\n");

        // Cenário 1: Deve disparar apenas o e-mail para o João (Critério: Artista "Iron Maiden")
        System.out.println("[Cenário 1] Adicionando o disco 'Powerslave'...");
        Disco disco1 = new Disco("Iron Maiden", "Powerslave", "Heavy Metal", 1984);
        repositorio.addDisco(disco1);
        System.out.println("--------------------------------------------------\n");

        // Cenário 2: Deve disparar dois alertas:
        // - SMS para Maria (Gênero: Rock)
        // - Push para Carlos (Título contém: "Dark Side")
        System.out.println("[Cenário 2] Adicionando o disco 'The Dark Side of the Moon'...");
        Disco disco2 = new Disco("Pink Floyd", "The Dark Side of the Moon", "Rock", 1973);
        repositorio.addDisco(disco2);
        System.out.println("--------------------------------------------------\n");

        // Cenário 3: Não deve disparar nenhuma notificação (Nenhum observador tem interesse)
        System.out.println("[Cenário 3] Adicionando o disco 'Discovery'...");
        Disco disco3 = new Disco("Daft Punk", "Discovery", "Electronic", 2001);
        repositorio.addDisco(disco3);
        System.out.println("--------------------------------------------------\n");

        // Cenário 4: Testando a remoção de um observador em tempo de execução
        System.out.println("[Cenário 4] Maria cancelou a assinatura de novos do gênero Rock.");
        repositorio.removerObservador(observadorMaria);

        System.out.println("Adicionando o disco 'Back in Black' (AC/DC - Rock)...");
        Disco disco4 = new Disco("AC/DC", "Back in Black", "Rock", 1980);
        repositorio.addDisco(disco4); // Não deve exibir o SMS da Maria, pois ela foi removida
        System.out.println("==================================================");
    }
}