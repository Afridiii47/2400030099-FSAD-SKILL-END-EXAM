# Shipment HQL Demo

Spring Boot Maven project for Hibernate Query Language operations on a `Shipment` entity.

## Package

All Java classes are under:

```text
com.klef.fsad.exam
```

## Database

The project is configured for MySQL database:

```text
fsadendexam
```

Update `src/main/resources/application.properties` if your MySQL username or password is different.

## Run

Start MySQL, then run:

```bash
mvn spring-boot:run
```

The `ClientDemo` class runs automatically on startup. It:

1. Inserts shipment records using persistent objects.
2. Deletes one shipment record by ID using HQL with a named parameter.
3. Prints records before and after deletion.
