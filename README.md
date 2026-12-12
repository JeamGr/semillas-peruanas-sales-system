# Semillas Peruanas - Sales Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MariaDB](https://img.shields.io/badge/MariaDB-003545?style=for-the-badge&logo=mariadb&logoColor=white)
![SQL](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![NetBeans](https://img.shields.io/badge/NetBeans-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)

## Overview

A Java desktop application developed as an academic
team project to support sales and administrative
operations for Semillas Peruanas.

The system integrates customer management, employee
management, product management and sales processing
through a graphical user interface and a relational
database.

## Features

- User authentication.
- Administrator and salesperson roles.
- Customer management.
- Employee management.
- Product and stock management.
- Sales registration.
- PDF sales document generation.
- Relational database integration through JDBC.

## System Architecture

```mermaid
flowchart TD
    A[Presentation Layer - Java Swing]
    B[Business Logic - Controllers]
    C[Data Access Layer - JDBC]
    D[(MariaDB Database)]
    E[Domain Models]

    A --> B
    B --> C
    C --> D
    B --> E
    C --> E
```

## Technologies

| Component | Technology |
|---|---|
| Programming language | Java 21 |
| User interface | Java Swing |
| Database | MariaDB |
| Database connectivity | JDBC |
| PDF generation | iTextPDF |
| Build tool | Apache Ant |
| IDE | Apache NetBeans |
| Architecture | Layered architecture |

## Database

The relational database consists of six tables:

- clientes
- usuarios
- productos
- presentaciones
- ventas
- detalle_venta

The database script includes synthetic demonstration
records. Original personal and commercial data have
been removed.

## Project Structure

```text
semillas-peruanas-sales-system/
├── desktop-app/
│   ├── src/
│   ├── nbproject/
│   ├── build.xml
│   └── manifest.mf
├── database/
│   └── sistema_de_ventas.sql
├── .gitignore
└── README.md
```

## Getting Started

### Requirements

- Java Development Kit 21.
- Apache NetBeans.
- MariaDB Server.
- MariaDB Java Client 3.3.2.
- iTextPDF 5.5.1.
- NetBeans AbsoluteLayout library.

### Installation

1. Clone the repository.
2. Start your local MariaDB server.
3. Import database/sistema_de_ventas.sql into
   a clean local database.
4. Create a local database user with appropriate
   permissions.
5. Configure DB_USER, DB_PASSWORD and optionally
   DB_URL as environment variables.
6. Place the required JAR dependencies in
   desktop-app/lib/.
7. Open desktop-app in Apache NetBeans.
8. Build and run the project.

Main class: InicioDeSistema.Inicio

### Demo Accounts

| Role | Username | Password |
|---|---|---|
| Administrator | admin_demo | demo123 |
| Salesperson | venta_demo | demo123 |

These accounts are intended for local testing only.

## Academic Context

Developed in 2025 as part of an Object-Oriented
Programming course in Computer Systems Engineering.

## Contributors

- Bustillos de la cruz, Renzo Martin
- Choque Lozano, Anneliese Melanie
- Esquivel Trigoso, Cesar Alexander
- Garcia Ramirez, Jeampierre Sebastian
- Peña Alvarez, Angie Abigail


## Limitations and Future Improvements

- Implement secure password hashing.
- Improve database connection management.
- Add automated unit and integration tests.
- Modernize dependency management.
- Improve exception handling.

## Disclaimer

This application is an educational project.
It is not intended for production use without
additional security improvements and testing.