# Sistema de Notificação Multicanal

Prova de conceito em console de um módulo de notificação que envia mensagens por **E-mail**, **SMS** e **Push**.
Trabalho da disciplina de Análise e Projeto de Sistemas (Aulas 9 a 15) — Sistemas de Informação, Unicatólica de Quixadá.

## Padrões de projeto aplicados

| Padrão | Categoria | Onde está no código |
|---|---|---|
| **Factory Method** (padrão principal da prova de conceito) | Criacional | pacote `notificacao.fabrica` |
| Decorator | Estrutural | pacote `notificacao.decorador` |
| Observer | Comportamental | pacote `notificacao.evento` |

## Estrutura

```
src/notificacao/
├── Main.java                  -> demonstração no console
├── modelo/                    -> Usuario, Notificacao, TipoCanal, StatusNotificacao
├── canal/                     -> CanalNotificacao (interface) e os canais Email, Sms e Push
├── fabrica/                   -> CriadorDeCanal (Factory Method) e os criadores concretos
├── decorador/                 -> CanalDecorator, CanalComLog, CanalComRetentativa
├── evento/                    -> Evento, OuvinteDeEvento, GerenciadorDeEventos
└── servico/                   -> ServicoNotificacao
docs/                          -> diagramas UML em PNG
```

## Diagramas UML

Os diagramas do projeto estão na pasta `docs/`:

- `classes.png` — diagrama de classes completo
- `sequencia.png` — diagrama de sequência do envio de uma notificação
- `factory.png`, `decorator.png`, `observer.png` — estrutura de cada padrão

## Como executar

Precisa apenas do JDK 17 ou superior (não usa Maven nem bibliotecas externas).

**Windows (PowerShell):**

```powershell
chcp 65001
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java "-Dstdout.encoding=UTF-8" -cp out notificacao.Main
```

**Linux / macOS:**

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp out notificacao.Main
```

## O que a demonstração mostra

1. Envio por e-mail (canal preferido do usuário).
2. Envio por SMS com falha simulada na primeira tentativa e sucesso na segunda.
3. Envio por push.
4. Push para um usuário sem dispositivo cadastrado: três tentativas e status `FALHA`.
5. Envio direto por um canal específico.
6. Histórico com o status final de cada notificação.

## Como adicionar um novo canal

1. Criar a classe do canal implementando `CanalNotificacao`.
2. Criar o criador dele estendendo `CriadorDeCanal` e implementando `criarCanal()`.
3. Adicionar o valor no enum `TipoCanal` e registrar o criador no `Main` com `registrarCriador(...)`.

Nenhuma classe de envio já existente precisa ser alterada.
