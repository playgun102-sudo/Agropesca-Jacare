# Etapa: Garrafa de Água arremessável

Foi adicionado um segundo projétil independente da Pinga. A Garrafa de Água pode ser lançada e, quando atinge o Jacaré, chama `setAgropesca(false)`, restaurando a forma quadrúpede e o nome “Jacaré”. Entrar em água ou em bolhas continua sendo outra forma de reverter.

O item aparece na aba Ingredientes do criativo. A implementação usa uma entidade de projétil separada, sem criar uma segunda entidade de Jacaré.

**Validação desta etapa:** JSONs e PNGs foram verificados e o ZIP foi testado. A compilação e o teste dentro do Minecraft ainda dependem de Java 25 e Gradle/Loom compatíveis.
