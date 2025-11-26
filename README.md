# Mutant Detector API - Examen MercadoLibre - Backend Developer

API REST desarrollada en Java con Spring Boot para detectar si un humano es mutante basándose en su secuencia de ADN. El proyecto sigue una arquitectura en capas, cuenta con optimizaciones de rendimiento, persistencia de datos y alta cobertura de pruebas.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![Coverage](https://img.shields.io/badge/Coverage-80%25-brightgreen?style=for-the-badge)

## 🚀 Deploy / Nube

La API se encuentra desplegada y accesible públicamente en Render.

👉 **URL Base:** [https://integradodesarollodesoftware-pacini.onrender.com](https://integradodesarollodesoftware-pacini.onrender.com)

- **Swagger UI (Documentación):** [https://integradodesarollodesoftware-pacini.onrender.com/swagger-ui.html](https://integradodesarollodesoftware-pacini.onrender.com/swagger-ui.html)

- **Health Check:** [https://integradodesarollodesoftware-pacini.onrender.com/actuator/health](https://integradodesarollodesoftware-pacini.onrender.com/actuator/health)

## 👤 Datos del Alumno

- **Nombre:** Pacini Emiliano
- **Legajo:** 51439
- **Comisión:** 3K09
- **Año:** 2025

## 🚀 Características Principales

### Algoritmo Optimizado:
- **Detección de secuencias:** Horizontales, verticales y diagonales.
- **Early Termination:** El algoritmo se detiene inmediatamente al encontrar más de una secuencia.
- **Validación O(1):** Verificación eficiente de caracteres válidos (A, T, C, G) utilizando Sets.
- **Validaciones robustas:** Para matrices NxN.

### Arquitectura y Tecnologías:
- **Spring Boot 3.3.5:** Framework principal.
- **H2 Database:** Base de datos en memoria para persistencia rápida.
- **JPA/Hibernate:** Mapeo objeto-relacional.
- **Gradle:** Gestor de dependencias y construcción.
- **Lombok:** Para reducción de código repetitivo (boilerplate).
- **Swagger/OpenAPI:** Documentación interactiva automática.
- **Docker:** Contenerización para despliegue universal.

### Seguridad y Eficiencia:
- **Generación de Hash SHA-256:** Para cada ADN analizado, evitando duplicados en la base de datos y mejorando la velocidad de respuesta para ADNs ya conocidos (Caché en BD).

## 🛠️ Instalación y Ejecución

### Prerrequisitos
- Java JDK 17 instalado.
- Git instalado.
- Docker (Opcional, si deseas ejecutar con contenedores).

### Opción 1: Ejecución Local con Gradle

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/EmilianoPacini/IntegradoDesarolloDeSoftware.git
   cd Mutantes
   ```

2. **Compilar y Ejecutar:**
   - En Windows:
     ```bash
     ./gradlew bootRun
     ```
   - En Linux/Mac:
     ```bash
     ./gradlew bootRun
     ```

3. **Verificar:** La app correrá en `http://localhost:8080`.

### Opción 2: Ejecución con Docker 🐳

Si prefieres no instalar Java/Gradle localmente, puedes usar Docker.

1. **Construir la imagen:**
   ```bash
   docker build -t mutantes-api .
   ```

2. **Ejecutar el contenedor:**
   ```bash
   docker run -p 8080:8080 mutantes-api
   ```

La aplicación estará disponible en `http://localhost:8080`.

## 📚 Documentación de la API

La API cuenta con documentación interactiva generada con Swagger UI.

- 👉 **Local:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- 👉 **Nube:** [https://integradodesarollodesoftware-pacini.onrender.com/swagger-ui.html](https://integradodesarollodesoftware-pacini.onrender.com/swagger-ui.html)

### Endpoints Principales

#### 1. Detectar Mutante
- **URL:** `POST /mutant`
- **Descripción:** Envía una secuencia de ADN para ser analizada.
- **Body (JSON):**
  ```json
  {
    "dna": [
      "ATGCGA",
      "CAGTGC",
      "TTATGT",
      "AGAAGG",
      "CCCCTA",
      "TCACTG"
    ]
  }
  ```
- **Respuestas:**
  - `200 OK`: Es un Mutante.
  - `403 Forbidden`: Es un Humano.
  - `400 Bad Request`: Datos inválidos (Matriz no cuadrada, caracteres erróneos, etc.).

#### 2. Estadísticas
- **URL:** `GET /stats`
- **Descripción:** Devuelve estadísticas de las verificaciones.
- **Respuesta (JSON):**
  ```json
  {
      "count_mutant_dna": 40,
      "count_human_dna": 100,
      "ratio": 0.4
  }
  ```

## 📊 Diagrama de Secuencia

Se ha diseñado un diagrama de secuencia para documentar el flujo lógico de la detección de mutantes, desde la petición HTTP hasta la persistencia en base de datos.

```mermaid
sequenceDiagram
    participant Client
    participant Controller
    participant Service
    participant Detector
    participant Repository
    participant DB

    Client->>Controller: POST /mutant (dna)
    Controller->>Service: analyzeDna(dna)
    Service->>Service: calculateHash(dna)
    Service->>Repository: findByDnaHash(hash)
    Repository->>DB: SELECT * FROM dna_record WHERE hash = ?
    DB-->>Repository: Result (Optional)
    Repository-->>Service: Result (Optional)

    alt Record Exists
        Service-->>Controller: return isMutant (from DB)
    else Record Not Found
        Service->>Detector: isMutant(dna)
        Detector-->>Service: boolean result
        Service->>Repository: save(new DnaRecord)
        Repository->>DB: INSERT INTO dna_record ...
        Service-->>Controller: return result
    end

    alt isMutant == true
        Controller-->>Client: 200 OK
    else isMutant == false
        Controller-->>Client: 403 Forbidden
    end
```
