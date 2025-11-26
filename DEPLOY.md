# Guía de Despliegue en Render

Sigue estos pasos para desplegar tu API en Render.com de forma gratuita.

## Prerrequisitos
1. Tener tu código subido a un repositorio en **GitHub** o **GitLab**.
2. Crear una cuenta en [Render.com](https://render.com).

## Pasos para el Despliegue

1. **Nuevo Web Service**:
   - En el dashboard de Render, haz clic en **New +** y selecciona **Web Service**.

2. **Conectar Repositorio**:
   - Selecciona tu repositorio `IntegradorDesarralloSoftware` (o el nombre que tenga en tu GitHub).
   - Si no aparece, asegúrate de haber dado permisos a Render para acceder a tus repositorios.

3. **Configuración del Servicio**:
   - **Name**: `mutant-detector-api` (o el nombre que prefieras).
   - **Region**: Elige la más cercana (ej. Oregon o Frankfurt).
   - **Branch**: `main` (o la rama donde esté tu código final).
   - **Root Directory**: Déjalo en blanco (si tu `Dockerfile` está en la raíz).

4. **Entorno de Ejecución (Runtime)**:
   - Render detectará automáticamente el `Dockerfile` en tu repositorio.
   - Asegúrate de que **Runtime** esté marcado como **Docker**.

5. **Plan**:
   - Selecciona **Free** (Gratis).

6. **Variables de Entorno (Opcional)**:
   - Si quisieras cambiar el puerto o configuración, podrías agregarlas aquí. Para este proyecto, el `Dockerfile` ya expone el puerto 8080 y la configuración por defecto funciona bien.

7. **Crear Web Service**:
   - Haz clic en **Create Web Service**.

## ¿Qué pasará ahora?
- Render comenzará a construir tu imagen Docker (esto puede tardar unos minutos la primera vez).
- Verás los logs de construcción en pantalla.
- Si todo sale bien, verás un mensaje de **Live** y la URL de tu servicio (ej. `https://tuproyecto.onrender.com`).

## Verificación
- Entra a la URL que te dio Render + `/swagger-ui.html` para ver la documentación.
- Ejemplo: `https://tuproyecto.onrender.com/swagger-ui.html`

## Solución de Problemas Comunes
- **Error de compilación**: Revisa que el nombre del JAR en el `Dockerfile` coincida con el generado por Gradle (ya lo hemos corregido a `ExamenMercado-1.0-SNAPSHOT.jar`).
- **Health Check falla**: Asegúrate de que la aplicación tarda menos de lo esperado en arrancar. El plan gratuito puede ser lento al inicio (Cold Start).
