# Etapa — verificação estática e preparação da compilação

Foram adicionados dois utilitários:

- `verificar_projeto.py`: valida a sintaxe dos JSON, metadados Fabric, referências de texturas de modelos de item, presença de recursos, cabeçalhos PNG/OGG e a configuração do modificador de spawn.
- `compilar-windows.bat`: verifica Java 25 e Gradle no PATH, executa o verificador e inicia `gradle --no-daemon clean build`.

## Como usar no Windows

1. Instale um JDK 25 e configure `JAVA_HOME` e `PATH`.
2. Instale Gradle 9.9.0, compatível com Loom 1.20-SNAPSHOT.
3. Abra a pasta do projeto e execute `compilar-windows.bat`.
4. Se falhar, copie o erro completo do terminal. Não considere o mod compilado até o Gradle terminar com sucesso.

## Limites desta etapa

A verificação estática não valida as assinaturas das APIs Java, não carrega o Minecraft e não testa animações, renderização, projéteis ou spawn em mundo. A compilação e o teste em jogo continuam pendentes.
