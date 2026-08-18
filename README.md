# 🌦️ Lab Padrões de Projeto - Clima

Projeto de estudo que aplica **padrões de projeto (Design Patterns)** em uma API REST com **Spring Boot**, seguindo a mesma lógica do [lab-padroes-projeto-spring](https://github.com/digitalinnovationone/lab-padroes-projeto-spring), da Digital Innovation One. A API consulta a previsão do tempo de uma cidade.
## 🧠 Padrões de Projeto aplicados

| Padrão | Onde é usado | Por quê |
|---|---|---|
| **Strategy** | `ClimaLocalStrategy` e `ClimaExternoStrategy` | Duas formas intercambiáveis de obter o clima: banco local (cache) ou API externa |
| **Facade** | `ClimaService` | Esconde do Controller a decisão de qual Strategy usar |
| **Singleton** | Beans gerenciados pelo Spring (`@Service`, `@Repository`) | O próprio container do Spring garante instância única |

## 🚀 Tecnologias

- Java 25
- Spring Boot 4.1.0
- Spring Web (MVC)
- Spring Data JPA
- H2 Database (em memória)
- OpenFeign (cliente HTTP declarativo)
- Springdoc OpenAPI (Swagger UI)
- Maven

## ⚙️ Como funciona

1. O cliente faz uma requisição `GET /clima/{cidade}`.
2. A `ClimaService` (Facade) verifica se existe uma consulta recente (menos de 2 horas) no banco H2.
3. Se existir → retorna o dado do cache (**Strategy local**).
4. Se não existir ou estiver expirado → consulta a **OpenWeatherMap API** via Feign, salva o resultado no H2 e retorna (**Strategy externa**).

## 📦 Como rodar o projeto

### Pré-requisitos
- Java 25 instalado
- Chave de API gratuita da [OpenWeatherMap](https://openweathermap.org/api)

### Configuração

1. Clone o repositório:
```bash
git clone https://github.com/RafaApS/ProjetoClima-API.git
cd ProjetoClima-API
```

2. Defina sua chave da API como variável de ambiente (nunca coloque a chave direto no código):
```bash
export OPENWEATHER_API_KEY=sua_chave_aqui
```

3. Rode a aplicação:
```bash
./mvnw clean spring-boot:run
```

### Endpoints

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/clima/{cidade}` | Retorna o clima atual da cidade informada |

**Exemplo:**
```
GET http://localhost:8080/clima/SaoPaulo
```

**Resposta:**
```json
{
  "cidade": "SaoPaulo",
  "temperatura": 24.5,
  "descricao": "céu limpo",
  "sensacaoTermica": 25.1,
  "umidade": 60
}
```

### Documentação interativa (Swagger)

Com o projeto rodando, acesse:
```
http://localhost:8080/swagger-ui.html
```

## 📚 Referência

Baseado no material do bootcamp **Santander 2026 - AI Java Back-end**, da [Digital Innovation One](https://web.dio.me).
