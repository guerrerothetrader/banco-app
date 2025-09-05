# 🏦 Banco App

Una aplicación bancaria básica construida con **Java 21**, **Spring Boot 3** y **Maven**.  
Este proyecto está diseñado como práctica para aplicar la arquitectura hexagonal (puertos y adaptadores) y reforzar conocimientos de backend con Java.

---

## 🚀 Tecnologías utilizadas
- **Java 21 (Eclipse Temurin JDK)**
- **Spring Boot 3**
- **Maven 3.9**
- **Spring Web**
- **Spring Data JPA** (opcional para persistencia)
- **H2 Database** (base de datos en memoria para pruebas)
- **Lombok** (para reducir boilerplate)

---

## ⚙️ Funcionalidades
- Crear cuentas bancarias.
- Consultar saldo.
- Realizar depósitos.
- Hacer retiradas de dinero.
- Preparado para extender con endpoints REST y servicios externos.

---

## 📂 Estructura del proyecto
bank-app/<br>
├── src/main/java/com/bank/bank_app/ <br>
│ ├── BankAppApplication.java # Clase principal (Spring Boot)<br>
│ ├── domain/ # Lógica de negocio (entidades, servicios)<br>
│ ├── application/ # Casos de uso<br>
│ ├── infrastructure/ # Adaptadores (DB, REST API, etc.)<br>
│ └── controllers/ # Controladores REST<br>
├── src/main/resources/<br>
│ └── application.properties # Configuración<br>
└── pom.xml # Configuración de Maven<br>

## 🌱 Futuras mejoras
✅ Autenticación y autorización con Spring Security. <br>
✅ Persistencia con MySQL o PostgreSQL.<br>
✅ Endpoints REST para gestionar clientes y cuentas.<br>
✅ Tests unitarios con JUnit + Mockito.<br>
✅ Dockerización de la aplicación.<br>

## 👨‍💻 Autor

Alberto Gómez Guerrero

GitHub: @guerrerothetrader

LinkedIn: [Alberto Gómez Guerrero](https://www.linkedin.com/in/alberto-g%C3%B3mez-guerrero-8888a6271/)
