# Click Counter Application - Contributing Guide

## Processo de Desenvolvimento

### 1. Configuração do Ambiente

```bash
# Clone o repositório
git clone https://github.com/gabrieldalmoro-un/projeto-aula.git
cd projeto-aula

# Crie uma branch de feature
git checkout -b feature/sua-feature-aqui
```

### 2. Desenvolvendo uma Feature

```bash
# Crie seu código seguindo os padrões:
# - Package structure: com.clickcounter.*
# - Classes Java: PascalCase
# - Métodos: camelCase
# - Constantes: UPPER_SNAKE_CASE

# Build local
mvn clean compile

# Execute os testes
mvn test

# Compile tudo
mvn clean package
```

### 3. Commit e Push

```bash
# Adicione suas mudanças
git add .

# Commit com mensagem descritiva
git commit -m "feat: adiciona nova funcionalidade X"
git commit -m "fix: corrige bug em Y"
git commit -m "docs: atualiza README"

# Push para a branch
git push origin feature/sua-feature-aqui
```

### 4. Pull Request

1. Abra um PR contra a branch `main`
2. Descreva suas mudanças
3. Aguarde revisão e CI/CD passar
4. Faça ajustes conforme solicitado
5. Após aprovação, fazer merge

## Convenções de Commit

- `feat:` - Nova funcionalidade
- `fix:` - Correção de bug
- `docs:` - Mudanças na documentação
- `style:` - Mudanças de formatação (sem lógica)
- `refactor:` - Mudança de código sem alterar funcionalidade
- `test:` - Adição ou atualização de testes
- `chore:` - Atualização de dependências ou build

Exemplo: `feat: adiciona endpoint POST /api/counter/increment`

## Padrões de Código

### Java
- Use Java 17+
- Siga convenções Spring Boot
- Use Lombok para reduzir boilerplate
- Adicione testes para toda lógica de negócio

### Frontend
- Use JavaScript moderno (ES6+)
- Organize CSS por componentes
- Torne o design responsivo

## Testando Localmente

```bash
# Inicie a aplicação
mvn spring-boot:run

# Acesse http://localhost:8080

# Use Docker Compose
docker-compose up -d
```

## Reporting de Issues

Se encontrar um bug:
1. Verifique se já não existe issue aberta
2. Abra uma nova issue com:
   - Descrição clara do problema
   - Passos para reproduzir
   - Comportamento esperado vs. atual
   - Versão do Java, Maven, etc.

## Licença

Ao contribuir, você concorda que suas mudanças serão licenciadas sob a mesma licença do projeto.
