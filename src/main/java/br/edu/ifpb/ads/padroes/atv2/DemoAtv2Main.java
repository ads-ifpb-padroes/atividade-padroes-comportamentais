package br.edu.ifpb.ads.padroes.atv2;

import java.util.List;

public class DemoAtv2Main {

    public static void main(String[] args) {
        Elemento p1 = new ProdutoFisico("Cadeira", 150.0);
        Elemento p2 = new ProdutoFisico("Mesa", 300.0);
        Elemento s1 = new Servico("Montagem", 50.0);

        List<Elemento> itens = List.of(p1, p2, s1);

        ImpressaoValoresVisitor impressao = new ImpressaoValoresVisitor();
        RelatorioImpostosVisitor relatorio = new RelatorioImpostosVisitor();

        for (Elemento e : itens) {
            e.accept(impressao);
            e.accept(relatorio);
        }

        System.out.println("Total de impostos: " + relatorio.getTotalImpostos());
    }
}
