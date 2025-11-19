# JerryMouse

JerryMouse é um projeto educacional que implementa um servidor web básico, semelhante ao Apache Tomcat porém em escala reduzida.  
O objetivo foi revisitar alguns topicos e fundamentos internos de um servidor de aplicações.

## Funcionalidades
- Servidor HTTP mínimo
- Suporte a servlets simples
- Pipeline básico de requisição e resposta
- Arquitetura focada em clareza e didática
- Métodos GET e POST

## Objetivo
Fornecer um código simples para estudo sobre:
- Parsing HTTP
- Ciclo de vida de servlets
- Despacho interno de requisições

## Como usar?

O servidor pode ser utilizado como uma dependencia em projetos Maven, porém vale ressaltar que é um projeto educativo e não deve ser utilizado em aplicações reais.

1. Baixar o codigo fonte do repositório
2. Instalar o JAR no repositório maven local com:
``` bash
    mvn clean install
```
3. Adicionar a dependencia no seu projeto maven:
``` xml
    <dependency>
      <groupId>br.dev.gvitorguimaraes</groupId>
      <artifactId>jerrymouse</artifactId>
      <version>0.0.1-SNAPSHOT</version>
    </dependency>
```
4. A classe Main do projeto deve chamar o construtor da classe WebServer, como no exemplo abaixo:
``` java
public class App 
{
    public static void main( String[] args )
    {
        new WebServer(8055);
    }
}
```
5. Os controllers devem extender a classe _JarryHttpServlet_ e possuir a anotação _@JerryServlet_
``` java
@JerryServlet(path="/teste")
public class TestController extends JerryHttpServlet {

}
```
6. Os controllers devem implementar os métodos abstratos doGet e doPost para que o server possa executar o método, conforme o exemplo
``` java
@JerryServlet(path="/teste")
public class TestController extends JerryHttpServlet {

	@JerryGET("/hello")
	public JerryHttpResponse doGet(JerryHttpRequest request) {
		
		return new JerryHttpResponse.Builder()
				.statusCode(StatusHttp.OK)
				.contentType("application/json")
				.content("{\"message\":\"hello,world\"}")
				.build();
	}

	@JerryPOST("/post")
	public JerryHttpResponse doPost(JerryHttpRequest request) {
		return new JerryHttpResponse.Builder()
				.statusCode(StatusHttp.OK)
				.contentType("application/json")
				.content("{\"message\":\"hello from POST\"}")
				.build();
	}
}
```
6. Para servir conteudo estático, basta criar os arquivos no diretorio do seu projeto src/main/resources/webapp
   
---

# JerryMouse

JerryMouse is an educational project that implements a minimal web server similar to Apache Tomcat, but in miniature form.  
Its purpose is to demonstrate the internal fundamentals of a Java application server.

## Features
- Minimal HTTP server
- Basic servlet support
- Simple request/response pipeline
- Architecture focused on clarity and learning

## Goal
Provide simple code for studying:
- HTTP parsing
- Servlet lifecycle
- Internal request dispatch

## License
MIT
