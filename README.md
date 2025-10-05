# Sistema de Biblioteca Comunitária

Sistema web para gerenciamento de biblioteca comunitária desenvolvido em Spring Boot.

## Funcionalidades

- **Gestão de Livros**: Cadastro, edição, exclusão e listagem
- **Gestão de Usuários**: Cadastro e listagem
- **Controle de Empréstimos**: Registro e devolução de livros
- **Relatórios**: Livros disponíveis, empréstimos ativos

## Tecnologias

- **Backend**: Spring Boot 3.x
- **Frontend**: Thymeleaf + Bootstrap
- **Database**: H2 (desenvolvimento)
- **Java**: 17+

## Requisitos Implementados

### Cadastro de Livros
- Título, autor, ano, status (disponível/emprestado)
- CRUD completo
- Status inicial: disponível
- Validação: título obrigatório

### Cadastro de Usuários
- Nome e e-mail
- Cadastro e listagem
- Validação: e-mail válido e único

### Controle de Empréstimos
- Vinculação livro→usuário
- Datas: retirada e devolução
- Status automático dos livros
- Validação: datas consistentes

### Listagens
- Todos os livros
- Livros disponíveis
- Empréstimos ativos

## Como Executar

```bash
# Clone o repositório
git clone <url-do-repositorio>

# Execute a aplicação
mvn spring-boot:run

# Acesse: http://localhost:8080