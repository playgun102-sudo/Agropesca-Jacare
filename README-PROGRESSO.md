# Agropesca Jacaré — progresso

Projeto Fabric para Minecraft Java 26.4.1. Este ZIP contém o código-fonte do mod; ainda não é um `.jar` compilado nem testado dentro do jogo.

## Funcionalidades já implementadas no código
- Entidade única Jacaré, com estado Agropesca sincronizado e salvo no mundo.
- Modelo procedural com pose quadrúpede e pose bípede, cabeça/focinho, pernas, braços, chapéu e banjo.
- Pinga arremessável: ao atingir o Jacaré, transforma-o em Agropesca Jacaré.
- Garrafa de Água arremessável: ao atingir o Jacaré, desfaz a transformação; entrar em água também reverte.
- Ao entrar em água, o Jacaré volta ao estado normal.
- Melodia original de banjo em OGG, reproduzida periodicamente enquanto transformado.
- Ovo de invocação registrado e incluído na aba de ovos do criativo.
- Spawn natural configurado para rios, pântanos e manguezais, com grupos pequenos.
- Regra de posicionamento natural registrada para nascer em solo firme (não dentro de blocos), nas áreas dos biomas configurados.

## Revisões desta etapa
- Corrigida uma referência de pacote ausente em `JacareRenderer.java`, que impedia localizar `AgropescaJacareClient.JACARE_LAYER` na compilação.
- Verificador estático ampliado para conferir referências entre pacotes e se as declarações `package` correspondem à estrutura de pastas.
- Registro dos renderizadores feito pelo método `EntityRenderers.register` na registry de cliente do Minecraft 26.4.
- Nome padrão “Jacaré” definido desde o nascimento da entidade; ao receber Pinga, muda para “Agropesca Jacaré”.
- Adicionada Garrafa de Água arremessável como segunda forma de reverter a transformação sem precisar encontrar um rio.
- Intervalo da música ajustado para acompanhar a duração real do arquivo OGG (aprox. 7,19 s), evitando silêncio longo entre riffs.
- Removida uma classe de interação vazia: a transformação é tratada diretamente pelo projétil da Pinga.
- Build atualizado para usar a propriedade `loom_version`, atualmente `1.20-SNAPSHOT`, em linha com a página oficial de versões do Fabric para 26.4.1.
- Corrigida a lista de repositórios Maven: agora inclui `https://maven.fabricmc.net/`, necessário para resolver dependências publicadas pelo Fabric.
- Adicionado workflow GitHub Actions para compilar automaticamente com Java 25 e Gradle 9.9.0 e publicar o JAR como artefato quando o projeto for enviado a um repositório GitHub.
- Conferidos os JSONs e a estrutura do ZIP.
- Revisado o registro de spawn: o modificador de bioma define os locais e o tipo de entidade declara posicionamento no chão com heightmap de movimento.

## O que ainda precisa ser feito
1. Compilar com Java 25 e Gradle compatível com Loom 1.20.
2. Resolver os erros de compilação que aparecerem, sem presumir que as APIs estão corretas antes do build.
3. Testar inicialização, renderização, ovo, spawn natural, arremesso da Pinga, persistência e reversão na água dentro do Minecraft 26.4.1.
4. Ajustar escala, hitbox, UVs/texturas e animações após observar o mob no jogo.
5. Gerar o `.jar` final somente depois de compilar e fazer os testes.

## Compilação automatizada

O projeto inclui `.github/workflows/build.yml`. Ao enviar o conteúdo do ZIP para um repositório GitHub, o workflow executa a verificação estática, tenta `gradle clean build` com Java 25/Gradle 9.9.0 e publica o JAR como artefato se a compilação passar. Isso ainda não foi executado nesta sessão.

## Ambiente desta sessão
O ambiente disponível tem Java 21 e não possui Gradle instalado. Minecraft 26.4 requer Java 25; por isso, não foi possível compilar nem gerar um `.jar` nesta sessão. A configuração de projeto foi preparada para Java 25, Loader 0.20.1, Fabric API 0.170.1+26.4.1 e Loom 1.20-SNAPSHOT.

## Preparação de verificação e compilação

Adicionados `verificar_projeto.py`, `compilar-windows.bat` e `.github/workflows/build.yml` para tornar a validação de recursos e a tentativa de build reproduzíveis. A verificação estática não substitui compilação Java nem teste dentro do jogo. Consulte `ETAPA-VERIFICACAO-COMPILACAO.md`.


## Ajuste da ferramenta de build (27/12/2026)

A configuração de CI foi alinhada ao Loom 1.20-SNAPSHOT: Gradle 9.9.0, com Java 25.
A versão anterior do workflow usava Gradle 9.8.0, enquanto a linha Loom 1.20 requer a linha 9.9.
A alteração foi feita no workflow e no verificador estático. O workflow ainda precisa ser executado em um repositório GitHub para confirmar a compilação.

### Correção de spawn e imports
- Corrigido o JSON de spawn natural para usar `count` e `weight`, conforme o formato de `fabric:add_spawns` do Fabric 26.4.
- Removida uma chamada para `PingaInteraction` que não tinha classe correspondente nesta versão; a Pinga continua transformando o Jacaré pelo impacto do projétil.
- Verificador estático agora checa imports internos e o formato do spawn: 12 verificações aprovadas.


## Etapa visual — atlas UV (27/12/2026)

O atlas do Jacaré foi ampliado para 128x64 sem deslocar as regiões antigas. Foram criadas regiões UV dedicadas para chapéu e banjo, e o verificador agora valida o tamanho do atlas, os pontos UV e os registros principais da entidade. Consulte `ETAPA-MODELO-UV.md`. A renderização ainda precisa de teste dentro do jogo.


## Etapa de entrega do artefato CI

O workflow do GitHub Actions agora publica apenas o JAR principal `agropesca-jacare-*.jar`, excluindo `*-sources.jar`. O JAR de fontes é útil para desenvolvimento, mas não deve ser instalado na pasta `mods`. O script Windows também filtra a listagem para destacar o arquivo instalável.

Esta alteração evita confusão na hora de baixar o artefato; ela não representa uma compilação executada.
