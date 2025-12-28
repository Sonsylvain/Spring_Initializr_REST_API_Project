# Spring Initializr REST API Project

This Project  involves building a complete REST API using Spring Initializr with a layered architecture (Controller → Service → Repository). The project includes:

* CRUD operations (Create, Read, Update, Delete)

* Exception handling with custom exceptions

* Swagger UI for API documentation

* H2 in-memory database with Spring Data JPA

* Postman/Swagger testing

## Technologies Used

* **Java** - latest compatible version, likely Java 17 or later
* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* **Maven** (Project builder)
* Thymeleaf
* Spring Boot DevTools

## Task Breakdown 
## 1. Project Setup and Basic REST Endpoint
**First**, I Created a new Spring Boot project using Spring Initializr in IntelliJ,
Selected dependencies: Spring Web, H2, Spring Data JPA, DevTools and Built the project structure with the following packages and their corresponding classes:
product, request, response, api, domain, repository, service, support, exception, shared/api/response.

![Directory Image](pictures/first.png)

**Well**, if I will be including all the screenshots of each class's **built code** shown in the above picture , this ReadMe guide will not be clean enough, I 
suggest for this step to use the attached PDF in project Directory [**Project build**] go ahead and create classes and their built codes in them as the guide suggests.

**However**, I will be referencing a class down bellow to show how I run and tested our application using Postman, the task is to send simple POST requests in JSON format to our running application, we run the application by using **FirstRestApiSpringApplication** class

![Directory Image](pictures/Application.png)


Download Postman application with the following link : https://www.postman.com/downloads/
after downloading, open the application and paste the following link in the Postman's URL box/address bar to connect to your running back end Spring Application: http://localhost:8080/api/v1/products/1

**Implemented**:
* Product entity
* ProductRepository with HashMap as temporary storage
* ProductController with POST /api/v1/products
* ProductService and ProductMapper

**Tested using Postman:**

![Directory Image](pictures/firstPOSTMAN.png)


## 2. Adding Swagger UI

Added dependency in pom.xml:

    <dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.0.0</version>
    </dependency>

![Directory Image](pictures/vchange2.8.1.png)

**Note**, the version was changed to the latest to avoid some errors, I run the application was not working, it was jumping with in the terminal output. I had to change the version to solve the issue.

**After that**, I added **@OpenAPIDefinition** to the main application class and
accessed Swagger UI at:
http://localhost:8080/swagger-ui/index.html
![Directory Image](pictures/swaggerUIoutput.png)

## 3. GET Endpoint by ID
* Added GET /api/v1/products/{id} in ProductController.
* Implemented find() method in ProductService and findById() in ProductRepository.
* Tested in using Postman to receive feedback message of the called {id} and 200 OK green ICON.
![Directory Image](pictures/Getresponse200OK.png).

## 4. Exception Handling
* Created ProductNotFoundException custom exception.
* Added ProductExceptionSupplier for cleaner exception throwing.
* Created ProductExceptionAdvisor (@ControllerAdvice) to handle exceptions globally.
* Returns 404 Not Found with a meaningful message.

**Message output with unclean exception throwing**
![Directory Image](pictures/ErrormessagebeforeExP.png)
**Message output after clean meaningful output when a product is not found**
![Directory Image](pictures/E/ExPworking.png)

## 5. PUT Endpoint (Update)
* Added PUT /api/v1/products/{id}.
* Created UpdateProductRequest extending ProductRequest.
* Updated ProductMapper to handle updates.

**Create/Posted a second product called Mistletoe first to be able to Update it**
![Directory Image](pictures/E/Post_Mistletoe_ID2.png)
**After I Updated the product Mistletoe to GreenBerries to check the functionality of PUT Endpoint**
![Directory Image](pictures/E/put_Update.png)
**Updating a resource that doesn't exist handler message**
![Directory Image](pictures/E/Handler_Message.png)

## 6. GET All and DELETE Endpoints

* Added GET /api/v1/products to return all products.
* Added DELETE /api/v1/products/{id} to remove a product.
* Tested both endpoints in Swagger/Postman.

**GET_requesting for id{2} to see the change of product GreenBerries**
![Directory Image](pictures/E/requesting_greenB.png)
**Added DELETE RequestHandler**
![Directory Image](pictures/F/Added_DELETE_RequestHandler.png)
**added_DeleteByd method in ProductRepository**
![Directory Image](pictures/F/DeleteByd.png)
**DELETING GreenBerries id done successful with a throw message code 204 NO Content-meaning no content with ID 1**
![Directory Image](pictures/F/delete_msg_success.png)
**returning "200" OK for GET ALL before adding any products**
![Directory Image](pictures/F/GETALL_200OK.png)
**Inserted some products in the  database to check for GET All /api/v1/products**
![Directory Image](pictures/F/GetAll.png)

## 7. Integrating H2 Database

Now here is the interesting past, testing using a relational database, before we proceed lets Understand what is H2 Database?

H2 is a lightweight, open-source, in-memory relational database written in Java. It's specifically designed for:

    * Development and testing (no installation required)
    * Embedded applications
    * Quick prototyping
    * Demo applications

Key Characteristics:
       
    * In-memory mode: Data exists only while the application is running (resets on restart)
    * Embedded mode: Runs in the same JVM as your application
    * Server mode: Can run as a separate server process
    * Zero configuration: No external database installation needed
    * Supports SQL: Uses standard SQL syntax (similar to MySQL/PostgreSQL)

We start by Configuring application.properties:
![Directory Image](pictures/G/app.properties.png)

    spring.h2.console.enabled=true
    spring.h2.console.path=/console
    spring.datasource.url=jdbc:h2:mem:testdb
    logging.level.org.hibernate.SQL=DEBUG

* Converted Product to JPA entity with @Entity, @Id, @GeneratedValue.
* Replaced ProductRepository with JpaRepository interface.
* Accessed H2 console at: http://localhost:8080/console

![Directory Image](pictures/G/DataBase_Console.png)
**Changed the JDBC_URL to jdbc:h2:mem:testdb to be able to log in**
![Directory Image](pictures/G/JDBC_URL_changed_name.png)
**Created the first Entity in class Product**
![Directory Image](pictures/G/FirstEntity.png)
**Entity Products in H2 Console**
![Directory Image](pictures/G/Entity_Product.png)

## THE QUIZ

How is it
possible that our ProductService class does not throw errors if it uses
methods not implemented in the ProductRepository class?

### **Solution**,

Although our ProductRepository is now an empty interface, the ProductService class can still use methods such as save, findById, findAll, and deleteById because of how Spring Data JPA and Java interfaces work together.

**Role of Interfaces in Java**

In Java, an interface does not need to provide method implementations itself. Instead, it can inherit method declarations from another interface. Any class that implements the interface must then provide the implementations of those methods.

In our case, ProductRepository does not implement methods directly but extends another interface[**JpaRepository**].

### **the test of the solution**,
Let see what happens if we try to remove **JpaRepository** Interface
![Directory Image](pictures/G/solution/removejp.png)
As we see the ProductService class inheritance got corrupted because there is no JpaRepository interface
![Directory Image](pictures/G/solution/Prd.png)


## 8. Final Testing of changes in H2 console

As from the above tasks I tested the endpoints using POSTMAN, with this last check I am going to use Swagger UI and H2 Console:

1. I Created 5 Products in Swagger UI using POST and run GETALL to check them together:
   ![Directory Image](pictures/G/solution/H/GETALL_swagger.png)
2. After that I Tested all the products in H2 Console:
   ![Directory Image](pictures/G/solution/H/see_all_H2Console.png)
3. Later, I updated the id{3} from Candy to Water:
   ![Directory Image](pictures/G/solution/H/update_id3.png)
4. I checked for the update in H2 Console:
   ![Directory Image](pictures/G/solution/H/check_for_id3_in_H2Console.png)
5. I Deleted id{2}:
   ![Directory Image](pictures/G/solution/H/delete_ID2_swagger.png)
6. Check if id{2} is still existing in the database:
   ![Directory Image](pictures/G/solution/H/check_ID2_exist_H2console.png)
7. Ensuring exception handling is working perfectly by calling and id that we deleted in this case is id{2}:
   ![Directory Image](pictures/G/solution/H/Product_not_found_ID2.png)

## API Endpoints Summary
| Methods | Endpoint | Description |
|---------|----------|-------------|
| POST    |/api/v1/products          |    Create a new product         |
|GET         |/api/v1/products          | Get all products            |
|GET         |/api/v1/products/{id}          | Get product by ID            |
| PUT        |/api/v1/products/{id}          | Update product by ID            |
|DELETE         | /api/v1/products/{id}         | Delete product by ID            |


