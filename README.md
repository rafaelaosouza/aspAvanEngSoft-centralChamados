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
└── relatorio/   
```

Os testes ficam em `src/test/java/centralchamados/`, no mesmo pacote da classe testada.

## Implementação dos padrões

- **Singleton** (`acesso`): o padrão garante que uma classe tenha uma única instância, com um ponto de acesso global a ela. Neste projeto, `Configuracao` guarda os dados que valem para o sistema inteiro (nome da empresa, e-mail remetente e horário de atendimento, das 8h às 18h por padrão). O construtor é privado, e todas as classes usam `Configuracao.getInstance()`.

## Regras de trabalho

1. Cada pessoa altera apenas os pacotes da sua área.
2. Mudanças em `modelo` ou nos contratos são feitas em um PR pequeno, e mergeado o quanto antes.
3. Uma branch por padrão, por exemplo `feature/state-chamado`.
4. Todo PR é revisado por outra pessoa do grupo antes de entrar na `main`.
5. Cada padrão tem sua própria classe de teste.
6. Atualize sua branch com a `main` constantemente.
