\# 🚀 Spring Boot Project Setup Guide



This guide explains how to create, configure, and run a Spring Boot project using Spring Initializr.



---



\## 📌 Step 1: Create a Project



Go to:



https://start.spring.io



Fill in the following details:



Project: Maven  

Language: Java  

Spring Boot Version: Latest Stable  

Group: com.example  

Artifact: demo  

Name: demo  

Description: Demo Spring Boot Project  

Packaging: Jar  

Java Version: 17 or 21 (LTS recommended)



---



\## 📦 Step 2: Add Dependencies



Click "Add Dependencies" and include:



Spring Web  

\- Used for building REST APIs and web applications  

\- Includes embedded Tomcat server  

\- Provides JSON support  



Lombok  

\- Reduces boilerplate code  

\- Generates getters, setters, constructors automatically  



Spring Data JPA  

\- Simplifies database operations  

\- Provides built-in CRUD functionality  

\- Uses Hibernate internally  



H2 Database  

\- Lightweight in-memory database  

\- Used for development and testing  

\- No external installation required  



After running the application, H2 Console is available at:  

http://localhost:8080/h2-console



---



\## 📥 Step 3: Generate and Open Project



1\. Click Generate  

2\. Download the ZIP file  

3\. Extract the ZIP file  

4\. Open the project in IntelliJ, Eclipse, or VS Code  



---



\## 📁 Project Structure



src/main/java/com/example/demo/  

&nbsp;   DemoApplication.java  



src/main/resources/  

&nbsp;   application.properties  



---



\## ▶️ Main Application Class



```java

package com.example.demo;



import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;



@SpringBootApplication

public class DemoApplication {



&nbsp;   public static void main(String\[] args) {

&nbsp;       SpringApplication.run(DemoApplication.class, args);

&nbsp;   }

}



