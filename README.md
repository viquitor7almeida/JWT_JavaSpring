# Tecnologias:

-Java
-SpringBoot

#Orientações:
Para utilização, altere os parâmetros no SecurityConfig de acordo com a API que irá utilizar o JWT, passe os endpoints que não utilizaram o jwt no bean SecurityFilterChain. Ajuste o JwtService seguindo os comentários baseando-se na api que está sendo trabalhada, Cria um controller que passe um endpoint /test, usando o serviço de geração de token baseado em um DTO correlacionado (de login, autenticação, isso depende da api que está sendo implementada), esse endpoint vai facilitar muito os testes locais, principalmente se for aplicado com alguma automação em uma API rest

#OBS: Todos os arquivos tem uma grande quantiade de comentários, baseie-se neles para ajustar a configuração para a sua api
