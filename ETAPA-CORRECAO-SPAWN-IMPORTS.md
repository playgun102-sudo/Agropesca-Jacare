# Etapa — correção de spawn e consistência dos imports

- Corrigido o modificador de bioma para o formato `fabric:add_spawns` usado pelo Fabric 26.4: cada entrada usa `count` e `weight` dentro de `spawners`.
- Removida a chamada para `PingaInteraction`, que era referenciada no inicializador mas não existia no código-fonte desta versão. A transformação continua sendo feita pelo projétil da Pinga ao atingir a entidade.
- Ampliado `verificar_projeto.py` para detectar imports internos sem classe correspondente e validar o formato atual do spawn.

A verificação estática passou com 12 verificações e nenhum erro. Ainda não é uma compilação Java nem um teste dentro do Minecraft.
