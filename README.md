# Spring-ORM-with-without-XML

Overview

This project demonstrates how to use Spring ORM with Hibernate using:

XML Configuration
Java-Based Configuration (Without XML)

It explains how Spring manages database operations, transactions, and object mapping internally.

Technologies Used
Java
Spring Framework
Spring ORM
Hibernate
Maven
MySQL (or any relational database)
Core Components Explained
1. DataSource

Definition:
Provides database connections.

Why it is used:

Centralizes database configuration
Avoids manual JDBC connection handling
Improves maintainability
2. LocalSessionFactoryBean

Definition:
A Spring factory bean used to create the Hibernate SessionFactory.

Why it is used:

Integrates Hibernate with Spring
Configures entity classes and database properties
3. SessionFactory

Definition:
A Hibernate object used to create Session objects.

Why it is used:

Thread-safe and created once
Entry point for database operations
4. Session

Definition:
A single connection instance used to interact with the database.

Why it is used:

Perform CRUD operations
Works within a transaction
5. HibernateTransactionManager

Definition:
Spring’s transaction manager for Hibernate.

Why it is used:

Handles transaction begin, commit, and rollback
Ensures data consistency
How Components Are Connected
DataSource
   ↓
LocalSessionFactoryBean
   ↓
SessionFactory
   ↓
Session
   ↓
DAO Layer
   ↓
HibernateTransactionManager
Working Flow
Application starts
Spring container initializes
Configuration is loaded (XML or Java Config)
DataSource is created
SessionFactory is built using LocalSessionFactoryBean
DAO layer gets Session from SessionFactory
TransactionManager manages transactions
Database operations are executed
Configuration Approaches
XML-Based Configuration
Uses applicationContext.xml
Beans are explicitly defined

Includes:

DataSource
SessionFactory
TransactionManager
Java-Based Configuration (Without XML)
Uses @Configuration and @Bean
Cleaner and modern approach

Key Annotations:

@Configuration
@Bean
@ComponentScan
How to Run
git clone https://github.com/Pambalivijaykumar/Spring-ORM-with-without-XML.git
cd Spring-ORM-with-without-XML
mvn clean install
Configure database credentials
Run the main class
Output
Performs CRUD operations using Hibernate
Shows transaction handling and database interaction
Key Takeaways
Spring simplifies Hibernate integration
Reduces boilerplate JDBC code
Java Config is preferred over XML in modern applications
Transaction management ensures data safety
