 Microservicio Tipo de Cambio - Quarkus

Proyecto  con **Quarkus 3.25.0** que permite consultar el **tipo de cambio** a través de una API externa, con un límite de **10 consultas diarias por cliente (DNI)**.  

##Tecnologías
- Java 21
- Quarkus 3.25.0
- Panache ORM (Hibernate)
- Rest Client Jackson
- H2 Database (en memoria)
- Swagger UI (SmallRye OpenAPI)

##Reglas de Negocio
- El **DNI** debe tener exactamente **8 dígitos numéricos**.
- Cada cliente puede realizar **máximo 10 consultas por día**.
- Si se supera el límite → se devuelve `429 Too Many Requests`.

## Para consultar la base de datos
http://localhost:8080/exchange/consultas
## Consultar el api
http://localhost:8080/q/swagger-ui/
##Configuración
Archivo: `src/main/resources/application.properties`

```properties
quarkus.datasource.db-kind=h2
quarkus.datasource.jdbc.url=jdbc:h2:mem:exchange_db;DB_CLOSE_DELAY=-1
quarkus.datasource.username=sa
quarkus.datasource.password=sa
quarkus.hibernate-orm.database.generation=update

quarkus.rest-client.tipo-cambio-api.url=https://free.e-api.net.pe/tipo-cambio
