# Microservicio de Cripto - Portal de Boletas

Este microservicio es un componente clave en el ecosistema de venta de boletas, encargado de la interacción con la blockchain de Polygon. Sus responsabilidades principales incluyen el despliegue de contratos inteligentes para eventos, la gestión de billeteras para los usuarios y el proceso de minteo de boletas como NFTs (Non-Fungible Tokens).

## Características Principales

*   **Despliegue de Contratos:** Permite desplegar nuevos contratos inteligentes en la red de Polygon para cada evento, asegurando un entorno aislado y seguro para la gestión de las boletas de dicho evento.
*   **Gestión de Billeteras:** Facilita la creación y administración de billeteras digitales para los usuarios, permitiéndoles almacenar y gestionar sus boletas NFT.
*   **Minteo de Boletas NFT:** Gestiona el proceso de creación (minteo) de las boletas como NFTs únicos en la blockchain, garantizando su autenticidad y propiedad.

## Tecnologías Utilizadas

*   **Lenguaje:** Kotlin
*   **Framework:** Spring Boot 4
*   **Acceso a Datos:** Spring Data JPA, Hibernate
*   **Base de Datos:** PostgreSQL (con soporte para H2 en perfiles de prueba)
*   **Migraciones de Base de Datos:** Flyway
*   **Interacción con Blockchain:** Web3j
*   **Contratos Inteligentes:** Solidity
*   **Documentación de API:** OpenAPI (Swagger)
*   **Construcción y Dependencias:** Gradle

## Arquitectura

El microservicio sigue una arquitectura hexagonal, con una clara separación entre el dominio, la infraestructura y la capa de aplicación. Esto facilita la mantenibilidad, testabilidad y evolución del sistema.

*   **Capa de Aplicación:** Orquesta los flujos de negocio, coordinando las interacciones entre el dominio y la infraestructura.
*   **Capa de Dominio:** Contiene la lógica de negocio principal y las entidades del dominio.
*   **Capa de Infraestructura:** Se encarga de las implementaciones concretas de los puertos definidos en el dominio, como la comunicación con la base de datos, la interacción con la blockchain y la exposición de la API REST.

## API Endpoints

La API del microservicio se encuentra documentada utilizando OpenAPI. A continuación, se describen los principales endpoints:

*   `POST /v1/contracts/deploy`: Inicia el despliegue de un nuevo contrato de evento.
*   `GET /v1/contracts/status/{jobId}`: Consulta el estado del despliegue de un contrato.
*   `POST /v1/wallets/generate`: Crea una nueva billetera para un usuario.
*   `GET /v1/wallets/{userId}`: Obtiene la información de la billetera de un usuario.
*   `POST /v1/tickets/mint`: Inicia el proceso de minteo de una boleta NFT.
*   `GET /v1/tickets/mint/{transactionId}`: Consulta el estado del proceso de minteo.

Para más detalles sobre los endpoints, modelos de datos y autenticación, por favor, consulte la especificación OpenAPI (`/src/main/resources/openapi.yaml`).

## Cómo Empezar

### Prerrequisitos

*   Java 21
*   Gradle
*   Docker (opcional, para levantar una instancia de PostgreSQL)

### Construcción

Para construir el proyecto, ejecute el siguiente comando:

```bash
./gradlew build
```

### Ejecución

Para ejecutar el microservicio, puede utilizar el siguiente comando:

```bash
./gradlew bootRun
```

El servicio estará disponible en `http://localhost:8080`.
