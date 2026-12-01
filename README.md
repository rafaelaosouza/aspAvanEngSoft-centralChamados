# Central de Chamados de TI

Sistema de central de chamados de TI em Java que aplica padrões de projeto GoF. Trabalho final da disciplina de Aspectos Avançados em Engenharia de Software (UFJF).

## Como rodar os testes

```
mvn test
```

## Estrutura

```
src/main/java/centralchamados/
├── modelo/        base comum: Chamado, Usuario, Perfil, Prioridade
├── ciclo/         
├── atendimento/   
├── acesso/        
├── integracao/    
├── acao/          ações reversíveis sobre chamados
└── relatorio/   
```

Os testes ficam em `src/test/java/centralchamados/`, no mesmo pacote da classe testada.

## Implementação dos padrões

- **Strategy** (`atendimento`): o padrão coloca cada algoritmo de uma família em uma classe própria, com a mesma interface, para que o algoritmo seja trocado sem alterar a classe que o usa. Neste projeto, `PrazoAtendimento` calcula o prazo do acordo de nível de serviço (SLA, do inglês *Service Level Agreement*) com uma estratégia `CalculoSla`, escolhida pela prioridade do chamado: `SlaBaixa` (72 horas), `SlaMedia` (24 horas), `SlaAlta` (8 horas) ou `SlaCritica` (4 horas).
- **Singleton** (`acesso`): o padrão garante que uma classe tenha uma única instância, com um ponto de acesso global a ela. Neste projeto, `Configuracao` guarda os dados que valem para o sistema inteiro (nome da empresa, e-mail remetente e horário de atendimento, das 8h às 18h por padrão). O construtor é privado, e todas as classes usam `Configuracao.getInstance()`.
- **Adapter** (`integracao`): o padrão converte a interface de uma classe em outra interface que o cliente espera, para que classes incompatíveis trabalhem juntas. Neste projeto, `ServicoEmailExterno` simula uma biblioteca de e-mail de terceiros, com o método `enviar(remetente, destinatario, assunto, corpo)`. O `NotificadorEmailAdapter` implementa o contrato `Notificador` do sistema e traduz cada notificação para essa chamada, buscando o remetente e o nome da empresa na `Configuracao`.
- **Builder** (`modelo`): o padrão separa a construção de um objeto com muitos atributos da sua representação, montando-o passo a passo. Neste projeto, `ChamadoBuilder` monta o `Chamado` com métodos encadeados (`setTitulo`, `setTipo`, `setSolicitante`...). O `build()` exige título e solicitante e, quando a prioridade não é informada, usa a prioridade padrão do tipo do chamado.
- **Chain of Responsibility** (`atendimento`): o padrão passa uma solicitação por uma cadeia de objetos até que um deles a trate, sem que o remetente saiba qual. Neste projeto, `NivelAtendimento` forma a cadeia de escalonamento: `AtendimentoN1` trata as prioridades baixa e média, `AtendimentoN2` trata a alta e `AtendimentoEspecialista` trata a crítica. Quando nenhum nível trata o chamado, o retorno é "Sem atendimento disponível".
- **Decorator** (`atendimento`): o padrão acrescenta comportamento a um objeto em tempo de execução, envolvendo-o em outro objeto com a mesma interface. Neste projeto, `SlaDecorator` envolve um `CalculoSla` do Strategy: `ClienteVipSla` reduz o prazo pela metade e `ForaDoHorarioSla` soma 12 horas. Os decoradores podem ser combinados, e a ordem muda o resultado (para a prioridade alta, VIP aplicado por último dá 10 horas; aplicado primeiro, 16 horas).
- **Command** (`acao`): encapsula alterações em chamados como ações executáveis e reversíveis. `AtribuirAtendenteAcao` e `AlterarPrioridadeAcao` guardam o valor anterior, e `GerenciadorAcoes` permite desfazer as ações executadas em ordem inversa.
- **State** (`ciclo`): representa cada estado do chamado como um objeto que controla as transições permitidas. Por exemplo, `EstadoAberto` inicia o atendimento e `EstadoEmAtendimento` pode encaminhar o chamado para aguardando ou resolvido.
- **Factory Method** (`modelo`): centraliza a criação dos tipos de chamado. `TipoChamadoFactory.obter` instancia `TipoIncidente`, `TipoProblema` ou `TipoRequisicao` pelo nome informado.
- **Observer** (`integracao`): permite que interessados sejam notificados quando o estado do chamado muda. `Chamado` publica a mudança e `SolicitanteObserver` envia uma notificação ao solicitante.
- **Bridge** (`integracao`): separa a mensagem de notificação do canal usado para enviá-la. `NotificacaoSimples` e `NotificacaoUrgente` trabalham com `CanalNotificacao`, que pode ser implementado por `CanalEmail` ou `CanalSms`.
- **Facade** (`atendimento`): oferece uma interface simples para abrir chamados e coordenar criação, cálculo de SLA, escalonamento, inscrição do observador e notificação inicial por meio de `CentralChamadosFacade`.
- **Iterator** (`atendimento`): permite percorrer os chamados da fila sem expor sua estrutura interna. `FilaAtendimento` implementa `Iterable<Chamado>`, e `PainelAtendimento` usa essa iteração para contar o total de chamados e os chamados de uma prioridade específica.
- **Memento** (`modelo`): o padrão guarda estados anteriores de um objeto para que ele possa voltar a qualquer um deles sem expor sua estrutura interna. Neste projeto, `Chamado` registra cada estado do State em uma lista, começando pelo `EstadoAberto`. O método `restauraEstado(indice)` volta o chamado ao estado daquela posição e avisa os observadores, então o solicitante também é notificado da restauração. Um índice fora da lista gera "Índice inválido".
- **Prototype** (`modelo`): o padrão cria objetos novos a partir da cópia de um objeto existente. Neste projeto, `Chamado` e `Usuario` implementam `Cloneable`, o que permite usar um chamado recorrente (por exemplo, troca de senha) como modelo. O `clone()` do chamado também copia o solicitante, o atendente e o histórico de estados, então alterar o clone não altera o original.
- **Composite** (`modelo`): o padrão organiza objetos em árvore e permite tratar um item isolado e um grupo de itens da mesma forma. Neste projeto, `Categoria` é a classe comum, `ItemCategoria` é a folha (por exemplo, "Rede") e `GrupoCategoria` guarda outras categorias (por exemplo, "Infraestrutura"). O método `getEstrutura()` monta a árvore inteira, e a `CentralChamadosFacade` usa essa árvore para validar a categoria de um chamado novo.
- **Proxy** (`acesso`): o padrão coloca um objeto intermediário na frente de outro para controlar o acesso a ele. Neste projeto, `OperacoesChamadoProxy` e `OperacoesChamadoReal` implementam a mesma interface `OperacoesChamado`. O proxy só repassa o fechamento e a exclusão de um chamado quando o usuário tem perfil de administrador. Para os outros perfis, lança "Usuário não autorizado".
- **Mediator** (`atendimento`): o padrão concentra a comunicação entre vários objetos em um mediador, para que eles não dependam uns dos outros. Neste projeto, `CentralAtendimento` recebe as mensagens dos solicitantes e encaminha cada uma ao setor responsável: reclamação para `SetorSuporte`, sugestão para `SetorMelhorias` e elogio para `SetorOuvidoria`. O solicitante não conhece os setores.
- **Template Method** (`relatorio`): o padrão define em uma classe abstrata os passos fixos de um algoritmo e deixa as subclasses implementarem apenas os passos que variam. Neste projeto, o método `gerar` de `RelatorioEncerramento` é `final` e sempre monta cabeçalho, corpo e rodapé. O `RelatorioResumido` preenche o corpo com número, título e prioridade do chamado. O `RelatorioDetalhado` acrescenta tipo, categoria, descrição, solicitante e atendente.
- **Visitor** (`relatorio`): o padrão acrescenta operações a uma família de classes sem alterar essas classes, colocando cada operação em um objeto visitante. Neste projeto, os tipos de chamado recebem um `VisitorTipo` pelo método `aceitar`. O `RelatorioTextoVisitor` descreve cada tipo em texto, e o `RelatorioJsonVisitor` descreve o mesmo tipo em formato JSON (*JavaScript Object Notation*).

## Diagramas
### Classe
![Diagrama de Classes](class-diagram.png)
### Estados
![Diagrama de Estados](state-diagram.png)


## Regras de trabalho

1. Cada pessoa altera apenas os pacotes da sua área.
2. Mudanças em `modelo` ou nos contratos são feitas em um PR pequeno, e mergeado o quanto antes.
3. Uma branch por padrão, por exemplo `feature/state-chamado`.
4. Todo PR é revisado por outra pessoa do grupo antes de entrar na `main`.
5. Cada padrão tem sua própria classe de teste.
6. Atualize sua branch com a `main` constantemente.
