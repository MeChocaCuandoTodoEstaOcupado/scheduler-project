# SchedulerProject

This is a system to help generate schedule for students to avoid classes times crossing or having empty periods between, and manage school/college group classes schedule offers

This repository contains the backend API and genetic algorithm logic

This is a java spring project using:
* java 17
* gradle 7.6
* spring 3.1.0
* mysql 11.5.2-MariaDB

## Development

to run the project you can use Schedule/gradlew
```
 sh Schedule/gradlew bootRun
```

on testing to load the DB tables definition or make changes on the table you can change:
`spring.jpa.hibernate.ddl-auto=none` -> `update` or `create-drop` this will also remove data
also ensure to change the default credentials of the database

## Running unit tests

to run the project tests you can use Schedule/gradlew
```
 sh Schedule/gradlew test
```
