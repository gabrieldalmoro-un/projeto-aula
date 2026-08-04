# Click Counter Application

Uma aplicação web simples e interativa de contador de cliques com animações suaves, desenvolvida com **Java Spring Boot** no backend e **HTML5 + CSS3 + JavaScript** no frontend.

## 🎯 Características

- ✨ **Grande botão interativo** com animações smooth
- 🎨 **Design moderno e responsivo** com gradientes
- ⚡ **Efeitos visuais** - Ripple effect, pulse animation, escala
- 📱 **Compatível com dispositivos móveis**
- 🔄 **API REST** para gerenciar o contador
- 💾 **Persistência em banco de dados** (H2 in-memory)
- ♻️ **Função de reset** com confirmação

## 🛠️ Tech Stack

### Backend
- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA** - Persistência de dados
- **H2 Database** - Banco de dados em memória
- **Lombok** - Redução de boilerplate
- **Maven** - Build tool

### Frontend
- **HTML5**
- **CSS3** - Animações e gradientes
- **JavaScript ES6** - Interatividade
- **Fetch API** - Chamadas AJAX

## 📋 Pré-requisitos

- **Java 17** ou superior
- **Maven 3.6+**
- Navegador moderno (Chrome, Firefox, Safari, Edge)

## 🚀 Instalação e Execução

### 1. Clone o repositório
```bash
git clone <repository-url>
cd projeto-aula
```

### 2. Build do projeto
```bash
mvn clean package
```

### 3. Execute a aplicação
```bash
mvn spring-boot:run
```

Ou usando o JAR gerado:
```bash
java -jar target/click-counter-1.0.0.jar
```

### 4. Acesse a aplicação
Abra seu navegador e acesse: `http://localhost:8080`

## 📚 API Endpoints

### GET `/api/counter`
Obtém o valor atual do contador.

**Resposta:**
```json
{
  "count": 5
}
```

### POST `/api/counter/increment`
Incrementa o contador em 1.

**Resposta:**
```json
{
  "count": 6
}
```

### POST `/api/counter/reset`
Reseta o contador para 0.

**Resposta:** 
Status 204 (No Content)

## 📁 Estrutura do Projeto

```
projeto-aula/
├── pom.xml                           # Configuração Maven e dependências
├── src/
│   ├── main/
│   │   ├── java/com/clickcounter/
│   │   │   ├── ClickCounterApplication.java     # Classe principal
│   │   │   ├── controller/
│   │   │   │   ├── PageController.java           # Controller para páginas
│   │   │   │   └── CounterController.java        # REST Controller
│   │   │   ├── service/
│   │   │   │   └── CounterService.java           # Lógica de negócio
│   │   │   ├── repository/
│   │   │   │   └── CounterRepository.java        # Acesso a dados
│   │   │   ├── model/
│   │   │   │   └── Counter.java                  # Entidade JPA
│   │   │   └── dto/
│   │   │       └── CounterDTO.java               # Data Transfer Object
│   │   └── resources/
│   │       ├── application.properties            # Configurações da app
│   │       ├── templates/
│   │       │   └── index.html                    # Template principal
│   │       └── static/
│   │           ├── css/
│   │           │   └── style.css                 # Estilos CSS
│   │           └── js/
│   │               └── app.js                    # Lógica frontend
│   └── test/
│       └── java/com/clickcounter/               # Testes unitários
├── .gitignore
└── README.md
```

## 🎨 Animações

### Pulse Animation
Quando o contador é atualizado, a exibição numérica faz uma animação de pulso.

### Button Click Animation
O botão tem efeito de escala ao ser clicado.

### Ripple Effect
Efeito de onda ao pressionar o botão (inspirado em Material Design).

### Slide In Animation
A página inteira desliza para dentro quando carrega.

## 🧪 Testes

Execute os testes com:
```bash
mvn test
```

## 🐳 Docker (Opcional)

Construa uma imagem Docker:
```bash
docker build -t click-counter:latest .
docker run -p 8080:8080 click-counter:latest
```

## 📝 Variáveis de Ambiente

Configure em `application.properties`:

```properties
server.port=8080                          # Porta do servidor
spring.datasource.url=jdbc:h2:mem:testdb  # URL do banco de dados
spring.jpa.hibernate.ddl-auto=update      # Estratégia de criação de schema
```

## 🤝 Contribuindo

1. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
2. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
3. Push para a branch (`git push origin feature/AmazingFeature`)
4. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.

## ✉️ Contato

Para dúvidas ou sugestões, abra uma issue no repositório.

---

**Desenvolvido com ❤️ em Java e JavaScript**