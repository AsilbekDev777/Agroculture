# Agriculture Backend Application

Agriculture Backend — bu **qishloq xo‘jaligi mahsulotlari savdosi** uchun mo‘ljallangan backend tizim.
Loyiha **Spring Boot** asosida yozilgan bo‘lib, foydalanuvchilar, fermerlar va administratorlar o‘rtasidagi biznes jarayonlarni boshqaradi.

---

## 🎯 Project Purpose

Tizim quyidagi muammolarni hal qiladi:
- Fermerlar o‘z mahsulotlarini joylashi
- Foydalanuvchilar mahsulotlarni ko‘rib, sotib olishi
- Administratorlar foydalanuvchilarni boshqarishi
- Role-based access orqali xavfsizlikni ta’minlash

---

## 🧩 Technology Stack

### Backend
- **Java 21**
- **Spring Boot**
- **Spring Web**
- **Spring Data JPA**
- **Spring Security**
- **JWT Authentication**
- **Hibernate**

### Database
- **MySQL 8**
- JPA + Hibernate ORM

### DevOps / Infrastructure
- Docker
- Kubernetes (kubeadm, single-node)
- Argo CD (GitOps)
- Prometheus & Grafana (Monitoring)

---

## 👥 User Roles & Responsibilities

### ADMIN
- Yangi foydalanuvchi yaratish
- FARMER va USER’larni boshqarish
- Test maqsadida mahsulot qo‘shish
- Tizimdagi barcha imkoniyatlarga ega

### FARMER
- Mahsulot qo‘shish
- O‘z mahsulotlarini ko‘rish
- Kimlar mahsulotni sotib olganini ko‘rish

### USER
- Mahsulotlar ro‘yxatini ko‘rish
- Mahsulot sotib olish

---

## 🔐 Authentication & Security

- Login JWT token asosida
- Har bir request Authorization header orqali tekshiriladi
- Role-based authorization (`ADMIN`, `FARMER`, `USER`)

---
s
## 🔗 Main APIs (initial)

| Method | Endpoint | Description |
|------|--------|------------|
| POST | `/auth/login` | Login |
| GET | `/api/products` | Mahsulotlar ro‘yxati |
| GET | `/api/products/{id}` | Bitta mahsulot |
| POST | `/api/products` | Mahsulot qo‘shish (ADMIN, FARMER) |
| DELETE | `/api/products/{id}` | Mahsulot o‘chirish |

---

## ⚙️ Application Configuration

Asosiy sozlamalar `application.properties` yoki environment variables orqali beriladi:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/agri_db
spring.datasource.username=agri_user
spring.datasource.password=agri_pass
spring.jpa.hibernate.ddl-auto=update
```

---
## Application Run
Terminaldagi maxsus komandalar
```shell
mvn clean package
java -jar target/agriculture.jar
```
### DevOps / Infrastructure
- Docker
- Kubernetes (kubeadm, single-node)
- Argo CD (GitOps)
- Prometheus & Grafana (Monitoring)

---

## Grafana
- Logs:
![Grafana](image2.png)
- Metrics:
![Grafana](image3.png)
![Grafana](image4.png)
![Grafana](image5.png)

---

## Argo-cd

![Argo CD](image1.png)

---
---
## Application Default Port

```shell
http://localhost:8081
```
