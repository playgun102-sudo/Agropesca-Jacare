# Agropesca Jacaré — etapa de entidade (código-fonte)

Esta etapa adiciona uma primeira implementação de servidor:
- ID da entidade: `agropesca_jacare:jacare`;
- entidade baseada em `PathfinderMob`;
- 24 pontos de vida e velocidade 0,22;
- IA simples: flutuar, caminhar sem destino fixo, olhar jogadores e observar o ambiente;
- modificador de spawn em rios, pântanos e manguezais, grupos de 1–2, peso 5;
- nome em pt_BR.

## Estado e limitações

Isto é um **pacote de código-fonte**, não um `.jar` instalável. Ainda faltam renderizador/modelo/textura da entidade, ovo de invocação registrado, item Pinga, transformação persistente/sincronizada, chapéu, banjo/música e testes em jogo.

A compilação não foi executada neste ambiente: ele possui Java 21, enquanto Minecraft 26.4 exige Java 25. Portanto, o código precisa ser compilado/testado com Java 25 e a toolchain da versão-alvo antes de ser considerado funcional. O spawn natural só deve ser ativado após validar a regra de spawn no jogo.

## Compilar no Windows (quando estiver com Java 25 instalado)

1. Abra esta pasta no terminal.
2. Execute `gradle build` com Gradle 9.9.0 instalado (compatível com Loom 1.20-SNAPSHOT).
3. O JAR será gerado em `build/libs/`.

Atenção: sem renderer, a entidade ainda não terá aparência visível no cliente. Esta etapa é a base lógica/registro, não a entrega final.
