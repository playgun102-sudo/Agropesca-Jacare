# Etapa de teste dentro do Minecraft

Este roteiro deve ser executado depois que `gradle clean build` gerar o JAR e ele for instalado em uma instância Fabric 26.4.1 com Java 25 e Fabric API compatível.

## Preparação

1. Faça backup do mundo antes de testar.
2. Instale o JAR em `.minecraft/mods` junto com Fabric API.
3. Inicie o jogo e confirme que não há erro de carregamento no log.
4. Entre em um mundo criativo e procure **Jacaré**, **Pinga** e **Água** no inventário.

## Testes de aceitação

- [ ] O ovo gera um único Jacaré quadrúpede, com nome visível.
- [ ] Jacarés aparecem naturalmente em rios, pântanos e manguezais, sem spawn excessivo.
- [ ] Arremessar Pinga e acertar o Jacaré transforma o mesmo indivíduo em Agropesca Jacaré.
- [ ] Na forma Agropesca, ele fica em pé, usa chapéu e segura o banjo.
- [ ] A música toca e reinicia sem sobrepor várias cópias do som.
- [ ] Arremessar Água nele reverte a forma e o nome.
- [ ] Entrar em água também reverte a forma.
- [ ] Salvar e recarregar o mundo mantém a forma Agropesca se o Jacaré ainda não entrou em contato com água.
- [ ] A transformação não duplica a entidade nem deixa chapéu/banjo visíveis depois da reversão.
- [ ] O jogo continua estável ao manter vários Jacarés carregados.

## Comandos úteis para diagnóstico

```mcfunction
/summon agropesca_jacare:jacare ~ ~ ~
/give @s agropesca_jacare:jacare_spawn_egg
/give @s agropesca_jacare:pinga 8
/give @s agropesca_jacare:agua 8
```

## Critério de conclusão

O mod só deve ser considerado pronto depois de: (1) build Gradle concluído com sucesso; (2) JAR instalado e carregado no Fabric 26.4.1; (3) todos os testes acima executados; e (4) eventuais erros corrigidos e testados novamente.

A verificação `python verificar_projeto.py` é estática: ela não substitui a compilação Java nem os testes no jogo.
