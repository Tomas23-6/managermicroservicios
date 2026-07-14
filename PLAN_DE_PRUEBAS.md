# 📑 Plan de Pruebas: Microservicio Gestión de Ganado

## 1. Objetivo y Alcance
Validar el correcto funcionamiento del microservicio **Gestión de Ganado**, asegurando el cumplimiento del patrón arquitectónico CSR (Controller-Service-Repository), la integridad de los datos (JPA/Hibernate), el manejo de errores HTTP y la resiliencia en la comunicación distribuida a través del API Gateway.

---

## 2. Herramientas de Testing
* **JUnit 5 & Mockito:** Para el aislamiento de capas (Service/Repository) y aserciones.
* **DataFaker:** Para la generación aleatoria y realista de datos de prueba (nombres, descripciones, fechas).
* **Spring WebTestClient / MockMvc:** Para validar la capa Controller y los estados HTTP.

---

## 3. Matriz de Casos de Prueba (CP)

### 🟢 CAPA SERVICE: Lógica de Negocio y Validaciones (Patrón CSR)

#### **CP-01: Registro exitoso de Atención Veterinaria**
* **Objetivo:** Verificar que el sistema permita registrar una atención veterinaria válida con datos consistentes.
* **Datos de Entrada (Generados con DataFaker):**
    * `idGanado`: 1
    * `descripcion`: *Texto aleatorio (Faker)*
    * `fecha`: *Fecha actual*
* **Resultado Esperado:** * El registro se almacena exitosamente en la base de datos (simulado con Mockito en el Repository).
    * La descripción devuelta no es nula ni vacía.
    * El ID del ganado asignado es exactamente 1.

#### **CP-02: Validación de Negocio - Descripción Obligatoria (Fallo)**
* **Objetivo:** Garantizar que las reglas de integridad impidan registrar atenciones con descripciones vacías o nulas.
* **Datos de Entrada:** * `idGanado`: 1
    * `descripcion`: `null` o `""`
* **Resultado Esperado:** El método del Service debe lanzar una excepción personalizada (ej. `IllegalArgumentException` o `BusinessException`).

---

### 🔵 CAPA CONTROLLER: Comunicación REST y Manejo de Errores

#### **CP-03: Endpoint POST - Respuesta HTTP 201 Created**
* **Objetivo:** Verificar que el controlador responda con el código de estado HTTP correcto al crear una atención.
* **Resultado Esperado:** Respuesta HTTP `201 Created` y un cuerpo JSON que coincida con el DTO documentado en Swagger.

#### **CP-04: Manejo Global de Errores - HTTP 400 Bad Request**
* **Objetivo:** Evaluar que el `@ControllerAdvice` capture las excepciones de negocio y devuelva un formato JSON limpio al cliente.
* **Resultado Esperado:** HTTP `400 Bad Request` con un JSON estructurado que explique el error (cumpliendo con la interoperabilidad de la rúbrica).

---

### 🟡 INTEGRACIÓN: API Gateway y Docker (Infraestructura)

#### **CP-05: Enrutamiento mediante API Gateway**
* **Objetivo:** Validar que las solicitudes dirigidas a `http://localhost:8080/api/v1/ganado/**` sean redirigidas correctamente por el Gateway hacia el microservicio en su contenedor local/Docker.
* **Resultado Esperado:** El Gateway procesa los filtros y retorna la respuesta del microservicio de forma transparente (HTTP `200 OK` / `201 Created`).