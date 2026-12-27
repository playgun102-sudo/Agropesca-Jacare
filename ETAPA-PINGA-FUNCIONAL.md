# Etapa: Pinga funcional (primeira implementação)

## O que foi acrescentado
- `ModItems.java`: registra `agropesca_jacare:pinga` e `agropesca_jacare:banjo`.
- A Pinga é lançada como projétil; ao acertar o Jacaré, ativa a forma Agropesca. A interação por clique direito não faz parte desta implementação.
- `JacareEntity.java`: adiciona estado Agropesca sincronizado entre servidor/cliente e salvo no NBT.
- Ao entrar em água ou em coluna de bolhas, o mesmo Jacaré volta ao estado normal.
- O nome visível muda entre “Jacaré” e “Agropesca Jacaré”.

## Como testar quando o projeto estiver compilado
1. `/give @s agropesca_jacare:pinga`
2. `/summon agropesca_jacare:jacare`
3. Segure a Pinga e clique com o botão direito no Jacaré.
4. Leve o Jacaré até a água: ele deve voltar ao estado normal.

## Limitações desta etapa
- A interação está implementada como oferecer a garrafa com clique direito no mob. Ainda não é um projétil arremessável; essa é a próxima melhoria para reproduzir literalmente a ideia de jogar a bebida nele.
- O modelo/renderizador ainda não lê o estado para erguer o corpo, colocar o chapéu e desenhar o banjo.
- O banjo está registrado, mas ainda não toca música.
- A entidade e os itens ainda precisam ser compilados e testados dentro do Minecraft 26.4.1. Este ambiente só tem Java 21 e não tem Gradle instalado; a configuração do projeto pede Java 25.
