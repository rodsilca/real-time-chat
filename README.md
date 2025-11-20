# Aplicação de Chat com Spring Boot

Este é um projeto de uma aplicação de chat em tempo real simples, desenvolvida utilizando Java com Spring Boot, WebSockets e Thymeleaf.

## Sobre o Projeto

A aplicação permite que usuários se conectem a uma sala de chat e troquem mensagens em tempo real. Ela utiliza o protocolo STOMP sobre WebSockets para comunicação bidirecional e Thymeleaf para renderização da interface do usuário.

## Tecnologias Utilizadas

*   **Java 21**: Linguagem de programação.
*   **Spring Boot 3.5.7**: Framework para desenvolvimento da aplicação.
*   **Spring WebSocket**: Para comunicação em tempo real via protocolo STOMP.
*   **Thymeleaf**: Template engine para renderização do HTML.
*   **Lombok**: Para redução de código boilerplate (Getters, Setters, etc.).
*   **Maven**: Gerenciador de dependências e build.

## Pré-requisitos

Para executar este projeto, você precisará ter instalado em sua máquina:

*   **Java JDK 21**
*   **Maven** (Opcional, pois o projeto inclui o wrapper `mvnw`)

## Como Executar

1.  **Clone o repositório:**

    ```bash
    git clone <url-do-repositorio>
    cd <nome-do-diretorio>
    ```

2.  **Navegue até o diretório da aplicação:**

    O código fonte da aplicação encontra-se dentro da pasta `app`.

    ```bash
    cd app
    ```

3.  **Compile e execute a aplicação:**

    Utilizando o Maven Wrapper (Linux/macOS):
    ```bash
    ./mvnw spring-boot:run
    ```

    Utilizando o Maven Wrapper (Windows):
    ```cmd
    mvnw.cmd spring-boot:run
    ```

    Alternativamente, se você tiver o Maven instalado globalmente:
    ```bash
    mvn spring-boot:run
    ```

4.  **Acesse a aplicação:**

    Abra o seu navegador e acesse o seguinte endereço:
    [http://localhost:8080/chat](http://localhost:8080/chat)

## Como Usar

1.  Ao acessar a página `/chat`, você verá a interface do chat.
2.  Digite seu nome (Remetente) e a mensagem que deseja enviar.
3.  As mensagens enviadas aparecerão para todos os usuários conectados na sessão.

## Estrutura do Projeto

*   `src/main/java/com/chat/app/AppApplication.java`: Classe principal que inicia a aplicação Spring Boot.
*   `src/main/java/com/chat/app/config/WebSocketConfig.java`: Configuração do WebSocket e STOMP.
*   `src/main/java/com/chat/app/controller/ChatController.java`: Controlador que gerencia os endpoints do chat e mensagens.
*   `src/main/java/com/chat/app/model/ChatMessage.java`: Modelo de dados da mensagem de chat.
*   `src/main/resources/templates/chat.html`: Página HTML do chat (Thymeleaf).

## Contribuição

Sinta-se à vontade para contribuir com melhorias para este projeto através de Pull Requests.
