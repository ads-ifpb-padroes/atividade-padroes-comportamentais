# Contexto da parte 2 da atividade 

Nesta parte da atividade, você irá implementar um sistema de acordo com os requisitos descritos abaixo e responder as perguntas na sequência, após implementar sua solução.

Você foi contratado para implementar a base de um sistema de relatórios de impostos para uma empresa que lida com diversos tipos de produtos e serviços.

Cada item tem um valor, mas os cálculos de impostos são diferentes dependendo do tipo de item. Além disso, futuramente o sistema também deverá gerar relatórios detalhados, estatísticas, e aplicar regras de auditoria, sem alterar as classes dos produtos.

Sua tarefa é implementar um sistema que permita calcular impostos sobre diferentes tipos de itens (por exemplo, produtos físicos e serviços). Cada tipo tem sua própria regra de imposto:

Produto Físico: 10% de imposto sobre o valor.
Serviço: 15% de imposto sobre o valor.

O sistema deve ser extensível, de forma que novas operações (como gerar relatório) possam ser adicionadas sem modificar as classes dos itens. Para essa atividade, implemente o padrão Visitor. Dois Visitors devem ser implementados: O primeiro para o Relatório de Impostos, de acordo com as regras citadas acima, o segundo apenas para Imprimir os valores dos produtos.

# Pergunta 01

Por que foi importante separar os visitantes (Visitor) dos elementos (ProdutoFisico e Servico)? O que isso permite em termos de extensão do sistema?

Essa separação é o ponto principal desse padrão, pois permite a separação entre a estrutura de dados e os algoritmos/operações relacionados a eles. Assim, é possível adicionar uma nova forma de calcular impostos ao sistema sem alterar as classes de ProdutoFisico ou Servico (Open/Close Principle); criar uma classe para gerar relatório que implemente Visitor, deixando os produtos e serviços sem alterações; deixar cada classe com função única de guardar as informações do produto ou serviço e o tratamento de impostos nos Visitors.

# Pergunta 02

Suponha que você precise adicionar um novo tipo de item (por exemplo, "Licença de Software") ao sistema tributário. O que você precisaria modificar no código usando o padrão Visitor?

Ao usar o padrão Visitor, é necessário fazer modificações em códigos já existentes para adicionar novos elementos. Usando o exemplo dado no enunciado, seria necessário:

- Criar uma classe específica 'LicencaSoftware' que implemente a interface de 'Item' para a adição padronizada do método 'accept(Visitor visitor)'
- Adicionar um método abstrato para a interface de 'Visitor': 'void visit(LicencaSoftware licenca)'
- Adicionar o novo método da interface 'Visitor' a todos os Visitors já criados anteriormente