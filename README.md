# Explorando Padrões de Projeto em Java (DIO)

Desafio prático do bootcamp da DIO. Este projeto foi criado para consolidar os conhecimentos em Padrões de Projeto (Design Patterns) utilizando **Java Puro**.

## 🎯 Padrões Implementados

- **Singleton:** Garante que uma classe tenha apenas uma instância e fornece um ponto global de acesso a ela. Usado na classe `ConfiguracaoSingleton` para simular configurações do sistema.
- **Strategy:** Permite definir uma família de algoritmos, encapsular cada uma delas e torná-las intercambiáveis. Usado para calcular diferentes tipos de frete (`FreteNormal` e `FreteExpresso`).
- **Facade:** Fornece uma interface unificada para um conjunto de interfaces em um subsistema. Usado na classe `PedidoFacade` para abstrair a complexidade de calcular o desconto e o frete de um pedido.

## 🚀 Como Executar
Como o projeto usa apenas Java Puro, você pode compilar e rodar a classe `Main.java` na sua IDE de preferência (IntelliJ, VS Code, Eclipse) ou pelo terminal:
```bash
javac src/main/java/br/com/dio/Main.java
java src.main.java.br.com.dio.Main
```

## 🔗 Referências
Repositório base da DIO: digitalinnovationone/lab-padroes-projeto-java