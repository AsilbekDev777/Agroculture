```mermaid
flowchart LR
    Farmer -->|Create Product| API
    API --> Database
    User -->|View Products| API
    User -->|Buy Product| API

```