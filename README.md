# Questão 2 — Backup e Restauração (Padrão Command)

Solução da Questão 2 da Lista Avaliativa II de **Padrões de Projetos Orientados a Objetos (IFPE Campus Belo Jardim)**.

## Problema
Registrar todas as ações executadas nos dispositivos automatizados de uma residência para que, após uma pane elétrica, o sistema consiga recarregar o histórico do disco e reexecutar todos os comandos na ordem exata.

## Onde o Padrão Command está implementado
- **`src/commands/Command.java`**: interface `Command` (`Serializable`) com `execute()`, `store()` (persiste em disco) e `load()` (recarrega a lista ordenada do disco).
- **`src/commands/*Command.java`**: comandos concretos para todos os 7 dispositivos do diagrama.
- **`src/devices/*.java`**: os 7 receptores (`Sound`, `TV`, `CeilingFan`, `GarageDoor`, `Hottub`, `Light`, `SecurityControl`).
- **`src/ControleRemoto.java`**: Invoker que executa/armazena cada comando e dispara a restauração após pane.

## Como compilar e executar
```bash
javac -d out src/devices/*.java src/commands/*.java src/*.java
java -cp out Main
```

## Registro de uso de IA e ajustes
Todo o passo a passo sugerido pela IA, os prompts utilizados e os ajustes realizados pela dupla estão documentados diretamente no histórico de commits (`git log`).
