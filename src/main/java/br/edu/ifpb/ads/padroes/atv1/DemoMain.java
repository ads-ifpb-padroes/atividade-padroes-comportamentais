package br.edu.ifpb.ads.padroes.atv1;

public class DemoMain {

    public static void main(String[] args) {
        RepositorioDiscos repo = new RepositorioDiscos();

        // Inscrições com diferentes canais
        Interesse i1 = new Interesse(TipoInteresse.TITULO, "Amor", new EmailNotificador());
        Interesse i2 = new Interesse(TipoInteresse.ARTISTA, "Maria", new SmsNotificador());
        Interesse i3 = new Interesse(TipoInteresse.GENERO, "Rock", new PushNotificador());

        repo.inscrever(i1);
        repo.inscrever(i2);
        repo.inscrever(i3);

        Disco d1 = new Disco("João e Maria", "Amor Eterno", "Rock", 1999);
        Disco d2 = new Disco("Banda X", "Outra Coisa", "Pop", 2020);

        repo.addDisco(d1); // deve notificar i1, i2 (artista contém 'Maria'), i3 (gênero 'Rock')
        repo.addDisco(d2); // não deve notificar
    }

}
