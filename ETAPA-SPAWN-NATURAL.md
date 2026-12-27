# Etapa — spawn natural

O Jacaré está incluído no modificador de bioma `fabric:add_spawns` para rios, pântanos e manguezais. O grupo é intencionalmente pequeno (peso 5, de 1 a 2 indivíduos) para não sobrecarregar o mundo.

O tipo da entidade também declara `SpawnPlacementType.ON_GROUND` com `Heightmap.Types.MOTION_BLOCKING_NO_LEAVES`, permitindo a seleção de posições de chão firme nos biomas escolhidos, em vez de tentar criar o mob dentro da água ou de blocos.

**Pendente de confirmação:** a geração real só pode ser validada em jogo, após compilar o mod e criar/explorar chunks novos. O modificador não retroage em chunks já gerados.
