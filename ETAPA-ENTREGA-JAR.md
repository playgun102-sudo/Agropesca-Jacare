# Etapa — entrega do JAR instalável

O projeto gera dois artefatos quando `withSourcesJar()` está ativo:

- `agropesca-jacare-0.2.0.jar`: mod principal, destinado à pasta `mods`;
- `agropesca-jacare-0.2.0-sources.jar`: código-fonte, não deve ser instalado como mod.

O workflow de CI foi ajustado para publicar somente o JAR principal e excluir `*-sources.jar`. O script `compilar-windows.bat` também filtra a listagem para destacar o arquivo instalável.

## Como identificar o resultado

Depois de um build bem-sucedido, procure `build/libs/agropesca-jacare-*.jar`, sem o sufixo `-sources`. Instale esse arquivo junto com Fabric API compatível, usando Minecraft 26.4.1 e Java 25.

A publicação do artefato só acontece depois que o Gradle conclui `clean build`. A validação estática Python, sozinha, não comprova que o mod compila nem que funciona dentro do jogo.
