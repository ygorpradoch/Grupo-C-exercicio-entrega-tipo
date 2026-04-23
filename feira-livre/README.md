# Feira Livre — Sistema de Gestão em Console

Sistema de gestão de feira livre em modo texto (console), desenvolvido em Java 17 com Maven, aplicando os princípios GRASP.

## Como compilar

```bash
mvn compile
```

## Como executar

```bash
mvn exec:java -Dexec.mainClass="feiralivre.Main"
```

Ou simplesmente (já configurado no pom.xml):

```bash
mvn exec:java
```

## Como gerar o JAR

```bash
mvn package
```

O JAR gerado estará em `target/feira-livre-1.0.0.jar`.

## Princípios GRASP aplicados

### Information Expert
As classes `Barraca` e `TipoBarraca` são responsáveis por validar seus próprios dados (nome obrigatório, mínimo de caracteres, tipo não nulo). Cada entidade conhece suas regras e executa `validar()` no construtor, evitando que essa lógica vaze para camadas externas.

### Creator
`TipoBarracaService` cria instâncias de `TipoBarraca` após verificar unicidade do nome. `BarracaService` cria instâncias de `Barraca` após buscar o `TipoBarraca` associado — quem tem as informações necessárias para criar um objeto é quem o instancia.

### Controller
`FeiraCLIController` é o único ponto de contato entre a interface de usuário (console) e os serviços. Não contém lógica de negócio: apenas lê a entrada, delega aos serviços e exibe o resultado, separando claramente apresentação de domínio.

### Low Coupling
Os serviços dependem apenas das interfaces `BarracaRepository` e `TipoBarracaRepository`, não das implementações concretas (`*Json`). Isso reduz o acoplamento entre camadas: é possível trocar a persistência para banco de dados sem alterar serviços ou controladores.

### High Cohesion
`TipoBarracaService` trata exclusivamente de `TipoBarraca`; `BarracaService` trata exclusivamente de `Barraca`. Cada classe tem uma única responsabilidade bem definida, facilitando manutenção e testes.

### Pure Fabrication
As classes `BarracaRepositoryJson` e `TipoBarracaRepositoryJson` não correspondem a conceitos do domínio do problema (feira, barraca, tipo). Foram criadas exclusivamente para satisfazer a necessidade técnica de persistência em JSON, sem poluir o domínio com detalhes de infraestrutura.

### Protected Variations
As interfaces `BarracaRepository` e `TipoBarracaRepository` protegem o sistema contra variações na estratégia de persistência. Qualquer mudança na forma de armazenar dados (JSON → banco relacional, por exemplo) impacta apenas a implementação concreta, sem propagar alterações pelas camadas de serviço e controle.
