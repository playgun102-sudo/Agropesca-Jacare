# Etapa: projétil da Pinga

Nesta etapa, o item Pinga foi alterado para lançar uma garrafa como projétil. O projétil deve ser renderizado como item e, ao atingir JacareEntity, ativa o estado Agropesca no mesmo mob. O item é consumido no lançamento, exceto no criativo.

## Importante

- Código-fonte adicionado: `PingaItem`, `PingaProjectile` e inicializador cliente.
- A interação direta com clique direito foi desativada.
- A transformação continua persistida pelo NBT e sincronizada pela entidade.
- Esta etapa ainda NÃO foi compilada nem testada dentro do Minecraft. As assinaturas de API para Minecraft 26.4.1 precisam ser confirmadas por uma compilação com Java 25, Gradle 9.9 e Fabric Loom 1.20.
- O renderer usa `ThrownItemRenderer` para exibir a textura da Pinga durante o voo.
