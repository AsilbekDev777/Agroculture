```mermaid
sequenceDiagram
    participant Client
    participant API
    participant AuthService
    participant DB

    Client->>API: POST /auth/login
    API->>AuthService: validate credentials
    AuthService->>DB: find user
    DB-->>AuthService: user + role
    AuthService-->>API: JWT token
    API-->>Client: token
```