# Product Document Management System

A small web application to create, view, update and delete product records.
Built with plain Java (Servlets + JSP), JDBC and MySQL, with an HTML/CSS front end.
No framework is used on purpose: the layers (model, DAO, service, controller) map directly onto Spring Boot.

## Tech stack
Java 17+, Servlets/JSP (Jakarta), JDBC, MySQL, HTML/CSS, Maven, Apache Tomcat 10.1

## Features
- Add, view, edit and delete products (full CRUD)
- Each product has 4 fields: Product ID, Product Name, Category, Version
- Input validation and duplicate-ID check
- SQL uses `PreparedStatement` throughout

## Project structure
```
src/main/java/com/atharv/pdms/
  model/       Product            (data)
  util/        DBConnection       (JDBC connection from db.properties)
  dao/         ProductDAO         (all SQL, CRUD)
  service/     ProductService     (validation / business rules)
  controller/  ProductServlet     (handles requests)
src/main/webapp/
  WEB-INF/views/   product-list.jsp, product-form.jsp
  css/style.css
sql/schema.sql
```

## Run it locally
1. Run `sql/schema.sql` in MySQL (Workbench or CLI).
2. Copy `src/main/resources/db.properties.example` to `db.properties` and put in your MySQL password.
3. Build the WAR: `mvn clean package` (creates `target/pdms.war`).
4. Copy `target/pdms.war` into Tomcat's `webapps` folder and start Tomcat.
5. Open http://localhost:8080/pdms/

## Screenshots
![Product list](screenshots/list.png)
![Add product form](screenshots/form.png)

## Moving to Spring Boot later
| This project | Spring Boot |
|---|---|
| Product | `@Entity` class |
| ProductDAO | `JpaRepository<Product, Integer>` |
| ProductService | `@Service` |
| ProductServlet | `@Controller` |
| JSP pages | Thymeleaf templates |
| db.properties | application.properties |
