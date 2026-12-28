# R$ 20 ou R$ 120?

Digite 20 em um orçamento que começa em 100. O resultado depende da operação. Este simulador em Java separa a base do adicional e exibe a memória de cálculo a cada mudança.

| Operação | Base | Adicional | Total |
| --- | ---: | ---: | ---: |
| Substituir a base original por 20 | 20,00 | 0,00 | 20,00 |
| Adicionar 20 à base original | 100,00 | 20,00 | 120,00 |
| Corrigir o adicional para 15 | 100,00 | 15,00 | 115,00 |

## Execute com JDK 17 ou superior

```bash
java src/main/java/estudo/Orcamento.java
java src/main/java/estudo/Orcamento.java 100 substituir 20
java src/main/java/estudo/Orcamento.java 100 adicionar 20
java src/main/java/estudo/Orcamento.java 1.005 adicionar 0.005
```

Para os testes parametrizados com JUnit 5, instale o Maven e rode `mvn test`.

## Decisões do modelo

- [Orcamento](src/main/java/estudo/Orcamento.java) é um registro imutável. Editar uma parcela cria outra versão e preserva a anterior.
- Substituir a base mantém qualquer adicional já definido. Editar o adicional troca a parcela anterior. Um campo adicional vazio vale zero.
- Os números são lidos como texto decimal com ponto, sem símbolo de moeda. Os valores negativos são rejeitados antes do arredondamento.
- Cada parcela usa `BigDecimal` com duas casas e `HALF_UP`. Assim, 1,005 e 0,005 tornam-se 1,01 e 0,01, totalizando 1,02. Somar antes de arredondar daria 1,01.

Esta é uma regra escolhida para uma simulação fictícia. Os [testes](src/test/java/estudo/OrcamentoTest.java) documentam os casos de limite.
