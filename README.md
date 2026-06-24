# 📝 API de Tarefas — Spring Boot (Dev Junior)

Projeto completo de uma API REST de lista de tarefas com Spring Boot.
Ideal para aprender e colocar no portfólio.

---

## 🚀 Como rodar

### Pré-requisitos
- Java 17+
- Maven 3.8+

### Passos
```bash
# 1. Entre na pasta do projeto
cd todoapp

# 2. Rode com Maven
./mvnw spring-boot:run

# Windows:
mvnw.cmd spring-boot:run
```

A API estará disponível em: **http://localhost:8080**

---

## 📡 Endpoints disponíveis

| Método | Rota                        | Descrição                        |
|--------|-----------------------------|----------------------------------|
| GET    | /tarefas                    | Lista todas as tarefas           |
| GET    | /tarefas?concluida=true     | Filtra por status                |
| GET    | /tarefas/{id}               | Busca por ID                     |
| GET    | /tarefas/buscar?titulo=...  | Busca por título                 |
| POST   | /tarefas                    | Cria nova tarefa                 |
| PUT    | /tarefas/{id}               | Atualiza tarefa completa         |
| PATCH  | /tarefas/{id}/concluir      | Marca como concluída             |
| DELETE | /tarefas/{id}               | Deleta tarefa                    |

---

## 🧪 Exemplos de uso (curl)

```bash
# Listar todas
curl http://localhost:8080/tarefas

# Criar nova tarefa
curl -X POST http://localhost:8080/tarefas \
  -H "Content-Type: application/json" \
  -d '{"titulo": "Estudar Java", "descricao": "Foco em POO"}'

# Atualizar
curl -X PUT http://localhost:8080/tarefas/1 \
  -H "Content-Type: application/json" \
  -d '{"titulo": "Estudar Java", "descricao": "Foco em Spring", "concluida": false}'

# Concluir
curl -X PATCH http://localhost:8080/tarefas/1/concluir

# Deletar
curl -X DELETE http://localhost:8080/tarefas/1
```

---

## 🗄️ Console H2 (banco de dados visual)

Acesse: **http://localhost:8080/h2-console**

- **JDBC URL:** `jdbc:h2:mem:tarefasdb`
- **Username:** `sa`
- **Password:** (deixar vazio)

---

## 🏗️ Estrutura do projeto

```
todoapp/
├── src/main/java/com/junior/todoapp/
│   ├── TodoAppApplication.java   ← ponto de entrada
│   ├── DataLoader.java           ← dados de exemplo
│   ├── model/
│   │   └── Tarefa.java           ← entidade (tabela no banco)
│   ├── repository/
│   │   └── TarefaRepository.java ← acesso ao banco
│   ├── service/
│   │   └── TarefaService.java    ← regras de negócio
│   └── controller/
│       ├── TarefaController.java      ← rotas REST
│       └── GlobalExceptionHandler.java ← tratamento de erros
├── src/main/resources/
│   └── application.properties    ← configurações
├── src/test/
│   └── TarefaServiceTest.java    ← testes automatizados
└── pom.xml                       ← dependências Maven
```

---

## 📚 Conceitos aplicados neste projeto

- **@RestController** — define endpoints REST
- **@Service** — camada de regras de negócio
- **@Repository + JpaRepository** — acesso ao banco sem escrever SQL
- **@Entity** — mapeamento objeto-relacional (ORM)
- **@Valid + @NotBlank + @Size** — validação automática
- **ResponseEntity** — controle dos status HTTP (200, 201, 204, 404)
- **@ExceptionHandler** — tratamento global de erros
- **CommandLineRunner** — execução de código na inicialização
- **@SpringBootTest** — testes de integração

---

## ⬆️ Próximos passos para evoluir o projeto

1. **Trocar H2 por MySQL/PostgreSQL** — alterar `application.properties` e dependência
2. **Adicionar Spring Security** — autenticação com JWT
3. **Criar DTOs** — separar o que recebe do que retorna
4. **Adicionar paginação** — `Pageable` no Repository
5. **Deploy na nuvem** — Railway, Render ou Heroku (gratuitos)
