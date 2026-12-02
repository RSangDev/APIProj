Esse projeto apresenta a implementação prática de 3 conceitos mostrados no curso:

Singleton: AppConfig guardando a porta e moeda.
Strategy: FreteStrategy define o contrato; Econômico, expresso e retirada implementam o calculo, novas modalidades podem ser implementadas na Facade.
Facade: FreteFacade é a única classe que o HTTP conhece, ela escolhe a estratégia, valida os dados, calcula e aplica a moeda do AppConfig.

Para testar basta rodar a aplicação e acessar no localhost, inserindo o tipo( retirada|expresso|econômico), peso e distancia.

ex: 
http://localhost:8080/frete?tipo=expresso&peso=2&distancia=300
