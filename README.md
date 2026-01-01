# Patient Management

## backend service

### Clone Project 
Build libary  `./mvnw spring-boot:run`

### Access database 
Open browser  `http://localhost:8080/h2-console` 

| Field    | Value             | 
| ------   | -------------------- | 
| JDBC URL | jdbc:h2:mem:testdb |
| Username | sa |
| Password | (blank) |


### Check API 
Open browser or postman `http://localhost:8080/api/patients`

| Method | Endpoint             | Description            |
| ------ | -------------------- | ---------------------- |
| GET    | `/api/patients`      | GET /api/patients?page=0&size=10&sortBy=id&direction=asc&name=John&pid=123 |
| GET    | `/api/patients/{id}` | Get patient by ID      |
| POST   | `/api/patients`      | Create new patient     |
| PUT    | `/api/patients/{id}` | Update patient         |
| DELETE | `/api/patients/{id}` | Delete patient         |




