# Prueba Técnica - Ingeniero Desarrollador Fullstack

**Nombre:** Agustin  Gomez
**Fecha:** Febrero 2026  

## Contexto
Aplicación interna para consultar ventas desde un Data Lake.  
- Backend: API REST con Spring Boot  
- Frontend: HTML + CSS + JS  

## Instrucciones de ejecución

### Requisitos
- Java 11 
- Maven 
- Extensión Live Server en VS Code (para frontend)

### Backend (API)
1. Entrar a la carpeta "sales-api"
2. Ejecutar: mvn clean spring-boot:run
3. La API estará en: http://localhost:8080/api/ventas  
    Pruebas rápidas probando en el navegador
- Health: http://localhost:8080/api/ventas/health
- Ventas por región: http://localhost:8080/api/ventas/por-region
- Cliente top: http://localhost:8080/api/ventas/cliente-top

### Frontend
1. Entrar a la carpeta "frontend"
2. Abrir "index.html"

## Parte 3 Preguntas solicitadas 
1. ¿Cómo escalarías esta solución si los datos estuvieran en AWS S3?
- Usar AWS SDK para Java (S3Client) para leer el JSON/Parquet directamente desde S3.  
- Para volúmenes grandes: migrar a "AWS Athena" (SQL sobre S3) + Lambda para exponer endpoints serverless.  
- Cachear resultados frecuentes con ElastiCache Redis o DynamoDB.  


2. ¿Cómo optimizarías el rendimiento si el volumen creciera 100 veces?

- Migrar datos a base de datos relacional "PostgreSQL" o NoSQL "DynamoDB".  
- Índices en columnas frecuentes (fecha, región, cliente).  
- Cachear agregaciones (/por-region, /cliente-top) con Redis (TTL 5-60 min).  
- Precomputar métricas diarias/semanal con jobs.  
- Paginación en /filtrar si se necesitan muchas filas.  
- Usar columnar storage "Parquet en S3 con Athena" para consultas analíticas.

3. ¿Cómo asegurarías la API frente a accesos no autorizados?

- Implementar "JWT" o "OAuth2" con Spring Security (Resource Server).  
- API Key en header (X-API-Key) para acceso interno.  
- Rate limiting con Bucket4j o Resilience4j.  
- HTTPS obligatorio + CORS restringido solo a dominios confiables.  


## Parte 4 — Validación de Autoría

- **Estructura de la solución**  
Backend: Spring Boot con datos en memoria Data Lake, DTOs para respuestas, endpoints RESTful.  
Frontend: HTML semántico + CSS simple + JS .  

- **Decisiones técnicas**  
- Sin frameworks frontend (React/Vite) para cumplir restricciones.  
- Manejo de fechas con LocalDate y @DateTimeFormat.  
- Gráfico de barras con Chart.js para visualización rapida.  
- CORS configurado globalmente para desarrollo.  
- Formato moneda chilena .

- **Parte más compleja**  
Configuración de CORS conflictos con allowCredentials. Resolviendolo con configuración global y allowCredentials en false.

**Tiempo total utilizado:** Aprox. 4 horas (backend 2 horas , frontend 2 horas "netamente la demora por el tema del CORS" )