# 🌱 Energy Plants API

API REST para gerenciamento de plantas de energia renovável.

## 🛠️ **Tecnologias Utilizadas**

- **Java 21** - Linguagem de programação
- **Spring Boot 3.5.4** - Framework web
- **Spring Data MongoDB** - Persistência de dados
- **MongoDB 7.0** - Banco de dados NoSQL
- **Docker & Docker Compose** - Containerização
- **Gradle** - Gerenciador de dependências

## 🚀 **Como Executar**

```bash
# Clonar o repositório
git clone <url-do-repositorio>
cd energy-plants-api

# Executar com Docker
docker-compose up --build -d

# A API estará disponível em: http://localhost:8080
```

## 📚 **Endpoints Disponíveis**

### **GET /api/v1/plants**

Busca todas as plantas cadastradas.

**Resposta:**

```json
{
  "data": [
    {
      "id": "68a3b50dcd55f5d9392f9225",
      "energyType": "Solar",
      "projectName": "Usina Solar SP",
      "operationType": "Geração Distribuída",
      "pvsystFileUrl": "",
      "location": {
        "state": "SP",
        "city": "São Paulo",
        "latitude": -23.5505,
        "longitude": -46.6333
      },
      "configuration": {
        "projectTypology": "Residencial",
        "projectStage": "Planejamento",
        "connectionType": "Baixa Tensão"
      },
      "classification": {
        "classificationType": "Micro"
      },
      "createdAt": "2025-08-19T12:07:32.51",
      "updatedAt": "2025-08-19T12:07:32.51"
    }
  ],
  "status": "success"
}
```

### **POST /api/v1/plants**

Cria uma nova planta.

**Corpo da Requisição:**

```json
{
  "energyType": "Solar",
  "projectName": "Nova Usina Solar",
  "operationType": "Geração Distribuída",
  "location": {
    "state": "SP",
    "city": "São Paulo",
    "latitude": "-23,5505",
    "longitude": "-46,6333"
  },
  "configuration": {
    "projectTypology": "Residencial",
    "projectStage": "Planejamento",
    "connectionType": "Baixa Tensão"
  },
  "classification": {
    "classificationType": "Micro"
  }
}
```

**Resposta:**

```json
{
  "data": {
    "id": "68a46a62354acb1751a3b5a9",
    "energyType": "Solar",
    "projectName": "Nova Usina Solar",
    "operationType": "Geração Distribuída",
    "pvsystFileUrl": "",
    "location": {
      "state": "SP",
      "city": "São Paulo",
      "latitude": -23.5505,
      "longitude": -46.6333
    },
    "configuration": {
      "projectTypology": "Residencial",
      "projectStage": "Planejamento",
      "connectionType": "Baixa Tensão"
    },
    "classification": {
      "classificationType": "Micro"
    },
    "createdAt": "2025-08-19T12:13:22.172",
    "updatedAt": "2025-08-19T12:13:22.172"
  },
  "status": "success"
}
```

## 📝 **Funcionalidades**

- ✅ **CORS desabilitado** - Permite requisições de qualquer origem
- ✅ **Parse de coordenadas** - Aceita latitude/longitude com vírgula ou ponto
- ✅ **Validação de dados** - Campos obrigatórios e formatos válidos
- ✅ **Padrão de resposta** - Todas as respostas seguem formato `{data, status}`
- ✅ **Persistência MongoDB** - Dados armazenados em banco NoSQL

## 🗄️ **Estrutura do Banco**

**Collection:** `plants`

```json
{
  "_id": "ObjectId",
  "energyType": "String",
  "projectName": "String",
  "operationType": "String",
  "pvsystFileUrl": "String",
  "location": {
    "state": "String",
    "city": "String",
    "latitude": "Double",
    "longitude": "Double"
  },
  "configuration": {
    "projectTypology": "String",
    "projectStage": "String",
    "connectionType": "String"
  },
  "classification": {
    "classificationType": "String"
  },
  "createdAt": "LocalDateTime",
  "updatedAt": "LocalDateTime"
}
```
