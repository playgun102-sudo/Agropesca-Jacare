# Etapa — correção do atlas visual

Nesta etapa, o modelo recebeu regiões UV próprias para o chapéu e o banjo.

- O atlas da entidade passou de 64x64 para 128x64, preservando a arte anterior na região original.
- O chapéu agora usa as regiões UV dedicadas à direita do atlas.
- O banjo agora usa a textura do item em uma região UV própria, em vez de amostrar a textura verde do corpo.
- A dimensão declarada pelo `LayerDefinition` foi alinhada ao atlas.
- O verificador estático passou a conferir as dimensões e os quatro pontos UV dedicados, além dos registros de atributos, spawn e renderizadores.

## Limite desta etapa

A conferência é estática. A aparência final, o encaixe do chapéu e a posição do banjo ainda precisam ser observados dentro do Minecraft 26.4.1. A compilação real também permanece pendente.

## Ajuste de pose do banjo

- Braços do estado Agropesca agora ficam projetados para a frente, aproximando as mãos do instrumento.
- A mão direita recebe uma oscilação curta e leve para sugerir a batida das cordas.
- O banjo acompanha o ritmo com movimento discreto; a animação não cria entidades, partículas ou sons adicionais.
- O movimento usa apenas seno/cosseno já disponíveis no modelo, mantendo custo de processamento mínimo.

A pose é uma primeira aproximação e precisa de validação visual dentro do Minecraft para acertar a posição exata das mãos em relação ao instrumento.
