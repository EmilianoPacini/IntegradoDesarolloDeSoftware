# 🧪 Estrategia de Testing - Mutant Detector

Este proyecto cuenta con una cobertura de código superior al **80%**, verificada automáticamente con JaCoCo durante el build.

## 1. Tests Unitarios (`MutantDetectorTest`)
Se probó exhaustivamente la lógica del algoritmo de detección de mutantes de forma aislada.
- **Casos Positivos:** Mutantes horizontales, verticales, diagonales y mixtos.
- **Casos Negativos:** Humanos sin secuencias o con solo una.
- **Casos Borde (Robustez):** 
  - Caracteres inválidos (Validación interna).
  - Filas nulas dentro de la matriz.
  - Matrices de gran tamaño (Performance check).
  - Matrices no cuadradas.
  - Arrays nulos o vacíos.

## 2. Tests de Servicios (`MutantServiceTest`)
Se utilizaron **Mocks** (Mockito) para aislar la lógica de negocio de la base de datos.
- Verificación de cálculo de Hash SHA-256.
- Verificación de lógica de Caché (si existe en DB, no re-calcula).
- Verificación de guardado en DB si es un ADN nuevo.
- Manejo de excepciones de base de datos y algoritmo.

## 3. Tests de Integración (`MutantControllerTest`)
Se utilizó **MockMvc** para simular peticiones HTTP reales al controlador.
- Validación de códigos de estado HTTP (200, 403, 400, 405).
- Validación de DTOs y constraints (`@ValidDnaSequence`).
- Verificación de respuestas JSON correctas (incluyendo mensajes "Es mutante" / "No es mutante").
- Manejo de JSON inválido o malformado.

## 4. Tests de Estadísticas (`StatsServiceTest`)
Verificación matemática de los cálculos de ratio.
- Casos de división por cero (0 humanos).
- Ratios decimales y exactos.
- Casos con base de datos vacía.

## Reporte de Cobertura
Para generar el reporte visual:
```bash
./gradlew test jacocoTestReport
```
El reporte se generará en: `build/reports/jacoco/test/html/index.html`
