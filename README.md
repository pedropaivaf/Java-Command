# Controle de Dispositivos de Casa Inteligente

Sistema que permite ligar, desligar e desfazer ações em dispositivos de uma casa inteligente através de um controle remoto.

## Domínio

Um controle remoto aciona dispositivos como lâmpadas e ar-condicionado. Cada ação executada fica registrada no histórico, permitindo desfazê-la na ordem inversa — como um "Ctrl+Z" para o ambiente físico.

## Padrão aplicado

**Command** — a interface `Comando` define `executar()` e `desfazer()`. Cada ação (ligar/desligar) é encapsulada em uma classe concreta que conhece o dispositivo alvo. O `ControleRemoto` atua como Invoker: dispara comandos e mantém um histórico para desfazer em pilha (LIFO).

## Como rodar

```bash
cd Java-Command
mvn test
```

8 testes passando.

## Diagrama de classes

![Diagrama de Classes](DiagramaDeClasses.png)
