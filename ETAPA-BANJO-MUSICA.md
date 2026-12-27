# Etapa: música original de banjo

- Foi criada uma pequena melodia original de aproximadamente 7,2 segundos, sintetizada para lembrar um banjo dedilhado.
- O áudio está em OGG/Vorbis mono, dentro de `assets/agropesca_jacare/sounds/banjo_riff.ogg`.
- `sounds.json` declara o som e a legenda em português.
- `ModSounds` registra o evento no registro de sons.
- Enquanto estiver no estado Agropesca, o Jacaré solicita a reprodução no servidor em intervalos de 240 ticks (12 segundos), evitando que as execuções se sobreponham.
- A água encerra o estado Agropesca; por isso, os próximos ciclos de música também param.

## Limitação atual

Esta etapa entrega o áudio e a chamada de reprodução, mas o modelo/renderizador ainda não está implementado. Portanto, ainda não há animação visual sincronizada das mãos no banjo, chapéu ou postura bípede. O código ainda precisa ser compilado e testado no Minecraft 26.4.1 com Java 25 e Gradle compatível.
