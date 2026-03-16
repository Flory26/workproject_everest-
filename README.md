# workProject — Gestionale con Spring Boot

Questo è un progetto gestionale generico sviluppato con Spring Boot e Maven. Include autenticazione JWT con utenti salvati nel database, validazione dei dati, paginazione e gestione delle eccezioni. Può essere usato come base kickstarter per altri progetti.

## Informazioni sul progetto

- Sviluppatore: Elena Florentina Diaconu 
- Data: 16 marzo 2026
- Tecnologie:
    - Backend:
        - Java 21
        - Spring Boot 4.0.3
        - Maven
        - Spring Data JPA / Hibernate
        - Spring Security + JWT (jjwt 0.11.5)
        - Spring Validation
        - Lombok
- Requisiti e installazioni sul tuo computer:
    - Java JDK 21
    - Eclipse / Spring Tools Suite (STS)
    - XAMPP con MySQL/MariaDB
    - Postman (per testare le API)

---

# Struttura del progetto

```
com.general.workProject
├── config
│   ├── CorsConfig.java
│   ├── PasswordEncoderConfig.java
│   └── SecurityConfig.java
├── controller
│   ├── AuthController.java
│   ├── CategoriaController.java
│   └── ItemController.java
├── dto
│   ├── CategoriaDTO.java
│   ├── ItemDTO.java
│   ├── LoginRequest.java
│   ├── LoginResponse.java
│   └── RegisterRequest.java
├── entity
│   ├── Categoria.java
│   ├── Item.java
│   └── Utente.java
├── exception
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── repository
│   ├── CategoriaRepository.java
│   ├── ItemRepository.java
│   └── UtenteRepository.java
├── security
│   ├── JwtAuthFilter.java
│   ├── JwtUtils.java
│   └── UserDetailsServiceImpl.java
└── service
    ├── CategoriaService.java (interfaccia)
    ├── ItemService.java (interfaccia)
    └── impl
        ├── CategoriaServiceImpl.java
        └── ItemServiceImpl.java
```

---

# Come iniziare

Prima di avviare il progetto assicurati di avere Java JDK 21 installato sul tuo computer.

Verifica la versione di Java con il comando:

`java --version`

## Verifica la versione di Java nel backend

Apri il file `pom.xml` e verifica cosa c'è dentro `<java.version>`:

```xml
<properties>
    <java.version>21</java.version>
</properties>
```

Modifica il numero in base alla versione di Java che hai installato.

## Configurazione del database

Assicurati di avere XAMPP installato e avviato con il servizio MySQL attivo.

Crea il database manualmente su phpMyAdmin visitando:

`http://localhost/phpmyadmin`

Clicca su **Nuovo**, inserisci il nome `workproject_db` e clicca **Crea**.

NOTA: Spring Boot non crea il database automaticamente, ma crea le tabelle al primo avvio. Devi quindi creare il database a mano prima di avviare il progetto.

Le tabelle create automaticamente da Hibernate sono:
- `categoria`
- `item`
- `utenti`

## Configurazione application.properties

Apri il file `application.properties` nel percorso:

`src/main/resources/application.properties`

```properties
spring.application.name=workProject
spring.datasource.url=jdbc:mysql://localhost:3307/workproject_db
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

jwt.secret=workProjectSecretKey2026WorkProjectSecretKey2026
jwt.expiration=86400000
```

NOTA 1: la porta di default di XAMPP MySQL è **3307**. Se il tuo MySQL gira sulla porta 3306, cambia il valore nella stringa di connessione.

NOTA 2: la password di default di XAMPP per l'utente root è vuota. Se hai impostato una password, inseriscila nel campo `spring.datasource.password`.

NOTA 3: in produzione cambia il valore di `jwt.secret` con una chiave più lunga e sicura.

## Avviare il backend

Apri il progetto in Eclipse o Spring Tools Suite.

Tasto destro sul progetto → **Run As → Spring Boot App**

Il backend si avvierà sulla porta **8080**.

Verifica nella console che compaia la scritta:

`Started WorkProjectApplication in X seconds`

---

# Autenticazione JWT

Il progetto utilizza Spring Security con autenticazione basata su token JWT. Gli utenti sono salvati nel database con password criptata BCrypt.

## Registrazione nuovo utente

Prima di poter fare il login devi registrare un utente.

```
POST http://localhost:8080/api/auth/register
Body (JSON):
{
    "username": "admin",
    "password": "admin123",
    "email": "admin@workproject.com",
    "ruolo": "ADMIN"
}
```

Risposta:
```json
{
    "message": "Utente registrato con successo!"
}
```

I ruoli disponibili sono:
- `ADMIN` — accesso completo
- `USER` — utente standard

## Login

Dopo la registrazione effettua il login per ottenere il token JWT.

```
POST http://localhost:8080/api/auth/login
Body (JSON):
{
    "username": "admin",
    "password": "admin123"
}
```

Risposta:
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "username": "admin",
    "role": "ROLE_ADMIN"
}
```

## Uso del token

Aggiungi questo header a tutte le chiamate API protette:

```
Authorization: Bearer <token_ricevuto>
```

NOTA: il token scade dopo **24 ore**. Dopo la scadenza dovrai effettuare nuovamente il login.

---

# API Reference

## Autenticazione (pubblica — no token richiesto)

| Metodo | URL | Descrizione |
|--------|-----|-------------|
| POST | `/api/auth/register` | Registra nuovo utente |
| POST | `/api/auth/login` | Login e ottieni token JWT |

## Categorie (token richiesto)

| Metodo | URL | Descrizione |
|--------|-----|-------------|
| GET | `/api/categorie` | Lista tutte le categorie |
| GET | `/api/categorie/{id}` | Categoria per ID |
| POST | `/api/categorie` | Crea nuova categoria |
| PUT | `/api/categorie/{id}` | Aggiorna categoria |
| DELETE | `/api/categorie/{id}` | Elimina categoria |

## Items (token richiesto)

| Metodo | URL | Descrizione |
|--------|-----|-------------|
| GET | `/api/items` | Lista tutti gli item |
| GET | `/api/items/{id}` | Item per ID |
| POST | `/api/items` | Crea nuovo item |
| PUT | `/api/items/{id}` | Aggiorna item |
| DELETE | `/api/items/{id}` | Elimina item |
| GET | `/api/items/paged?page=0&size=10&sortBy=id` | Lista paginata |
| GET | `/api/items/search/nome?nome=xxx` | Cerca per nome |
| GET | `/api/items/search/prezzo?prezzoMin=x&prezzoMax=y` | Cerca per fascia di prezzo |
| GET | `/api/items/search/categoria?categoriaId=x` | Cerca per categoria |

---

# Esempi di utilizzo con Postman

## 1. Registra un utente
```
POST http://localhost:8080/api/auth/register
Body (JSON):
{
    "username": "admin",
    "password": "admin123",
    "email": "admin@workproject.com",
    "ruolo": "ADMIN"
}
```

## 2. Effettua il login
```
POST http://localhost:8080/api/auth/login
Body (JSON):
{
    "username": "admin",
    "password": "admin123"
}
```

## 3. Crea una categoria
```
POST http://localhost:8080/api/categorie
Headers: Authorization: Bearer <token>
Body (JSON):
{
    "nome": "Elettronica",
    "descrizione": "Prodotti elettronici"
}
```

## 4. Crea un item
```
POST http://localhost:8080/api/items
Headers: Authorization: Bearer <token>
Body (JSON):
{
    "nome": "Smartphone",
    "descrizione": "Smartphone ultimo modello",
    "prezzo": 599.99,
    "quantita": 10,
    "categoriaId": 1
}
```

## 5. Lista paginata
```
GET http://localhost:8080/api/items/paged?page=0&size=5&sortBy=nome
Headers: Authorization: Bearer <token>
```

## 6. Cerca per nome
```
GET http://localhost:8080/api/items/search/nome?nome=Smart
Headers: Authorization: Bearer <token>
```

## 7. Cerca per fascia di prezzo
```
GET http://localhost:8080/api/items/search/prezzo?prezzoMin=100&prezzoMax=800
Headers: Authorization: Bearer <token>
```

---

# Validazione dei dati

Il progetto include la validazione automatica dei dati in input.

Esempio di risposta in caso di errore di validazione:

```json
{
    "messages": {
        "prezzo": "Il prezzo deve essere positivo",
        "nome": "Il nome è obbligatorio",
        "quantita": "La quantità non può essere negativa"
    },
    "error": "Validation Failed",
    "status": 400
}
```

Regole di validazione per **Item**:
- `nome` — obbligatorio, tra 2 e 100 caratteri
- `descrizione` — opzionale, massimo 255 caratteri
- `prezzo` — deve essere un valore positivo
- `quantita` — non può essere negativa

Regole di validazione per **Categoria**:
- `nome` — obbligatorio, tra 2 e 100 caratteri
- `descrizione` — opzionale, massimo 255 caratteri

Regole di validazione per **Registrazione**:
- `username` — obbligatorio, tra 3 e 50 caratteri, deve essere unico
- `password` — obbligatoria, minimo 6 caratteri
- `email` — obbligatoria, deve essere una email valida e unica
- `ruolo` — opzionale, default `USER`

---

# Note importanti

- Le tabelle del database vengono create automaticamente da Hibernate al primo avvio
- Il CORS è configurato per il frontend React su porta **5173**
- Lombok elimina il boilerplate code (getter, setter, costruttori)
- Il progetto è strutturato con il pattern **Service Interface + Implementation** per maggiore flessibilità
- La gestione delle eccezioni è centralizzata nel `GlobalExceptionHandler`
- Le password sono criptate con **BCrypt** nel database
- Il token JWT scade dopo **24 ore** (86400000 ms)
- In produzione cambiare il `jwt.secret` con una chiave più sicura
