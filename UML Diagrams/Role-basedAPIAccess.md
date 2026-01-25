```mermaid
flowchart TD
    USER -->|View & Buy| ProductAPI
    FARMER -->|Add Product| ProductAPI
    ADMIN -->|Manage All| ProductAPI
    ProductAPI --> Database

```