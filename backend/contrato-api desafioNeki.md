# Contrato de API — Sistema Skill

Base URL (dev): `http://localhost:8080/api`

Todos os endpoints (exceto Login) exigem o header:
```
Authorization: Bearer {token}
```

---

## 1. Login
**POST** `/auth/login` — público

**Request**
```json
{
  "login": "usuario1",
  "senha": "senha123"
}
```

**Response 200**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIs...",
  "usuarioId": 1,
  "login": "usuario1"
}
```

**Response 401** (credenciais inválidas)
```json
{
  "mensagem": "Login ou senha inválidos"
}
```

---

## 2. Cadastro
**POST** `/auth/cadastro` — público

**Request**
```json
{
  "login": "usuario1",
  "senha": "senha123"
}
```

**Response 201**
```json
{
  "id": 1,
  "login": "usuario1"
}
```

**Response 409** (login já existe)
```json
{
  "mensagem": "Login já cadastrado"
}
```

---

## 3. Listar Skills do Usuário
**GET** `/usuarios/{usuarioId}/skills` — autenticado

**Response 200**
```json
[
  {
    "id": 10,
    "skillId": 2,
    "nome": "React",
    "descricao": "Biblioteca JavaScript para construção de interfaces",
    "imagemUrl": "https://cdn.jsdelivr.net/gh/devicons/devicon/icons/react/react-original.svg",
    "level": "Avançado"
  }
]
```
> `id` = id da associação (usuario_skill), usado para editar/excluir.
> `skillId` = id da skill em si.

---

## 4. Listar Skills Disponíveis (para a combo da modal)
**GET** `/skills` — autenticado

**Response 200**
```json
[
  { "id": 1, "nome": "Java", "imagemUrl": "..." },
  { "id": 2, "nome": "React", "imagemUrl": "..." }
]
```

---

## 5. Associar Skill ao Usuário
**POST** `/usuarios/{usuarioId}/skills` — autenticado

**Request**
```json
{
  "skillId": 2,
  "level": "Avançado"
}
```

**Response 201**
```json
{
  "id": 10,
  "skillId": 2,
  "nome": "React",
  "level": "Avançado"
}
```

**Response 409** (usuário já tem essa skill)
```json
{
  "mensagem": "Skill já associada a este usuário"
}
```

---

## 6. Atualizar Level da Associação
**PUT** `/usuario-skills/{id}` — autenticado

**Request**
```json
{
  "level": "Especialista"
}
```

**Response 200**
```json
{
  "id": 10,
  "level": "Especialista"
}
```

---

## 7. Excluir Associação
**DELETE** `/usuario-skills/{id}` — autenticado

**Response 204** (sem corpo)

---

## Convenções gerais
- IDs numéricos (`BIGINT`), correspondendo aos gerados pelas sequences do banco.
- Erros seguem o formato `{ "mensagem": "..." }` com o status HTTP apropriado (400, 401, 404, 409).
- Datas, se necessárias no front, em formato ISO 8601 (`yyyy-MM-dd'T'HH:mm:ss`).
- Token JWT deve ser enviado em todas as chamadas exceto `/auth/login` e `/auth/cadastro`.
