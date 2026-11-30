# PARCIAL FINAL – PROGRAMACIÓN IV | FORMA A

**Semanas:** 13–16 · **Modalidad:** individual, práctica en IDE · **Valor:** 5,0 (1,0 por punto).

**Nombre:** ____________________  **Fecha:** ____________________

## 1. Preparación del computador

1. Instale o verifique JDK 17 (o 21), Maven 3.9.x y un IDE Java (IntelliJ IDEA, VS Code con Extension Pack for Java o Eclipse). Compruebe `java -version` y `mvn -version` en una terminal.
2. Descomprima este ZIP. Abra **la carpeta raíz**, donde está `pom.xml`, como proyecto Maven. Espere la importación de dependencias. Se usa Spring Boot 3.5.7 en ambos módulos para mantener una única versión de laboratorio. La primera descarga requiere Internet.
3. Desde esa raíz ejecute `mvn clean package -DskipTests`. La plantilla original compila por diseño; los métodos pendientes todavía no cumplen los ejercicios. El código incorrecto del punto 5 se entrega comentado.
4. Abra dos terminales en esa misma raíz. En la primera ejecute `mvn -pl mvc spring-boot:run` (puerto 8080); en la segunda `mvn -pl reactivo spring-boot:run` (puerto 8081). Detenga con Ctrl+C. Reinicie el módulo afectado después de editar y guardar código.
5. Use una tercera terminal para las pruebas `curl` que aparecen abajo (en Windows use `curl.exe` en lugar de `curl`). Ejecute desde la raíz para encontrar los JSON de `ejemplos/`. También puede usar Postman, pero debe conservar evidencia de estados, cabeceras y cuerpos.

**Importante:** no hay que crear una base de datos ni mezclar MVC y WebFlux. Son dos aplicaciones independientes. No cambie paquetes, nombres de clases, firmas dadas, POM ni archivos de infraestructura. Escriba código propio en los cinco archivos indicados. Se permiten métodos auxiliares privados dentro del mismo archivo. No use respuestas fijas, pseudocódigo ni nuevas dependencias. La evaluación usa datos adicionales y no solo los ejemplos de esta guía. No se admiten soluciones generadas por terceros; las condiciones sobre uso de herramientas durante el examen serán indicadas por el docente.

## 2. Ejercicios (1,0 por punto)

### Punto 1 — Servicio HTTP (Semana 13)
**Edite:** `mvc/src/main/java/edu/universidad/parcial/BibliotecaController.java`.

Implemente un controlador Spring que atienda `GET /servicios/biblioteca?usuario=Ana`. Reciba el parámetro opcional `usuario`. Si está ausente use `Visitante`; si se envía vacío o solo espacios, responda HTTP 400 con el JSON de error. Quite espacios iniciales/finales de un valor válido. Devuelva HTTP 200 y JSON con la clave `mensaje`. Debe funcionar con cualquier nombre válido.

Pruebas (MVC):

```bash
curl -i "http://localhost:8080/servicios/biblioteca?usuario=Ana"
curl -i "http://localhost:8080/servicios/biblioteca"
curl -i "http://localhost:8080/servicios/biblioteca?usuario=%20%20"
curl -i "http://localhost:8080/servicios/biblioteca?usuario=%20Luisa%20"
```

Esperado: 200 `{"mensaje":"Bienvenido, Ana"}`; 200 `{"mensaje":"Bienvenido, Visitante"}`; 400 `{"error":"Usuario inválido"}`; 200 con el mensaje para `Luisa` sin espacios adicionales.

### Punto 2 — API REST (Semana 14)
**Edite:** `mvc/src/main/java/edu/universidad/parcial/LibroController.java`.

Los records `Libro` y `LibroRequest`, el servicio en memoria y el GET de verificación ya están incluidos. La clase tiene inyección por constructor y ruta base `/api/libros`. Implemente `crear` y `eliminar` (anotaciones y cuerpo):
- POST `/api/libros` recibe JSON, delega en `servicio.crear`, retorna 201, cuerpo del recurso creado y cabecera Location que identifica ese recurso (use su ID generado).
- DELETE `/api/libros/{id}` obtiene el ID desde la ruta, delega en `servicio.eliminar` y retorna 204 sin cuerpo.
- Propague 400 para datos inválidos (nombre/título ausente o en blanco, valor numérico nulo o no positivo) y 404 para recursos inexistentes. El servicio ya implementa estas reglas; no lo modifique.

Pruebas (MVC, ejecutar en orden):

```bash
curl -i -X POST http://localhost:8080/api/libros -H "Content-Type: application/json" --data-binary "@ejemplos/valido.json"
curl -i -X POST http://localhost:8080/api/libros -H "Content-Type: application/json" --data-binary "@ejemplos/invalido.json"
curl -i http://localhost:8080/api/libros/1
curl -i -X DELETE http://localhost:8080/api/libros/1
curl -i http://localhost:8080/api/libros/1
curl -i -X DELETE http://localhost:8080/api/libros/1
```

En un arranque limpio el POST válido crea ID 1 (si ya creó registros, sustituya 1 por el ID devuelto). Esperado: 201 + Location y JSON con ID y datos `{"titulo":"Java","paginas":120}`; 400; 200; 204 sin cuerpo; 404; 404.

### Punto 3 — Reactor (Semana 15)
**Edite:** `reactivo/src/main/java/edu/universidad/parcial/ProcesadorReactivo.java`.

Implemente los métodos `procesar` y `contar`. Ambos reciben un `Flux<Solicitud>` arbitrario. Seleccione únicamente elementos con `activa=true` y `prioridad >= 3`. `procesar` debe devolver `Flux<String>` con el formato `SOL-ID`, conservando el orden de la fuente; `contar` devuelve `Mono<Long>` con el total que satisface ambas condiciones, incluso 0 si no hay coincidencias. Utilice operadores de Reactor; no use bucles, listas intermedias, `block()` ni `subscribe()`.

Fuente de prueba entregada (no modificar):

```java
Flux.just(
    new Solicitud(11, 4, true),
            new Solicitud(12, 2, true),
            new Solicitud(13, 5, false),
            new Solicitud(14, 3, true)
);
```

Pruebas (reactivo, los endpoints de verificación ya están implementados):

```bash
curl -i http://localhost:8081/api/v1/pruebas/procesar
curl -i http://localhost:8081/api/v1/pruebas/contar
```

Esperado: HTTP 200 con `["SOL-11","SOL-14"]` y HTTP 200 con `2`, respectivamente. El primer endpoint agrupa el Flux únicamente para mostrar el resultado del laboratorio; su método debe seguir retornando un Flux.

### Punto 4 — Streaming SSE (Semana 16)
**Edite:** `reactivo/src/main/java/edu/universidad/parcial/PrestamoController.java`.

Implemente el controlador y el método `eventos()` para atender `GET /api/v1/reactive/prestamos` con `Flux<String>` y tipo de contenido `text/event-stream`. Genere exactamente 4 eventos, uno cada 1 segundo(s), comenzando desde 1 segundo(s) y numerando desde 1. Termine el flujo después del último valor. No use `Thread.sleep()`, `block()`, `subscribe()` ni emita una lista de golpe.

```bash
curl -i -N http://localhost:8081/api/v1/reactive/prestamos
```

Esperado: 200, Content-Type `text/event-stream` (puede incluir charset), los eventos separados en el tiempo y cierre normal:

```text
data:Prestamo 1

data:Prestamo 2

data:Prestamo 3

data:Prestamo 4
```

### Punto 5 — Depuración con WebClient (Semana 16)
**Edite:** `reactivo/src/main/java/edu/universidad/parcial/EstadoClienteService.java`.

El método `consultarEstado()` contiene una cadena incorrecta comentada, seguida de un retorno provisional. Corrija el único error de la cadena original, reemplace el cuerpo provisional y conserve firma, ruta, timeout de 3 segundos, transformación y fallback. La solución debe ser no bloqueante. No modifique el WebClient inyectado ni la fuente de prueba. El código original es:

```java
public Mono<String> consultarEstado() {
        return cliente.get()
                .uri("/api/v1/fuente/estado")
                .retrieve()
                .bodyToFlux(String.class)
                .timeout(Duration.ofSeconds(3))
                .map(valor -> "Estado: " + valor)
                .onErrorResume(error -> Mono.just("Fuente no disponible"));
}
```

Pruebas (reactivo):

```bash
curl -i http://localhost:8081/api/v1/fuente/estado
curl -i http://localhost:8081/api/v1/reactive/estado-remoto
```

Esperado: 200 `SERVICIO_ACTIVO` y 200 `Estado: SERVICIO_ACTIVO`. Para probar el fallo, detenga el módulo reactivo y arránquelo con una URL de fuente no disponible (verifique que ese puerto no esté ocupado):

```bash
mvn -pl reactivo spring-boot:run "-Dspring-boot.run.arguments=--demo.fuente.url=http://localhost:65534"
curl -i http://localhost:8081/api/v1/reactive/estado-remoto
```

Esperado: 200 con `Fuente no disponible` (fallback de laboratorio). Detenga y reinicie normalmente después de la prueba. No cambie permanentemente la configuración.

## 3. Entrega en GitHub (reemplaza cualquier instrucción anterior de entrega en ZIP)

- Fecha límite: **30 de noviembre de 2026, 18:00 (Colombia, UTC-5)**. El commit y su publicación en GitHub deben quedar realizados antes o a las 18:00:00.
- Use el repositorio GitHub existente asignado por el docente. No cree otro repositorio ni haga merge a `main` o `master`.
- La rama remota debe llamarse exactamente `parcial_final` y el proyecto debe estar dentro de la carpeta `parcial_final/` en la raíz del repositorio. Dentro de esta carpeta deben quedar `pom.xml`, `FORMA.txt` (con `A`), `mvc/`, `reactivo/`, `ejemplos/` y `EVIDENCIAS.md`.
- Diligencie `EVIDENCIAS.md`, ejecute `mvn clean package -DskipTests` desde la carpeta del parcial y guarde todos los archivos.
- Desde la raíz del repositorio Git ejecute:

```bash
git branch --show-current
git status --short
git add -- parcial_final/
git diff --cached --stat
git commit -m "Parcial final Programacion IV - Forma A"
git push -u origin parcial_final
git rev-parse HEAD
git ls-remote origin refs/heads/parcial_final
```

- Compruebe que ambos SHA coinciden y que los archivos aparecen en la rama en GitHub. El docente debe tener acceso de lectura. No cambie la fecha de commits, no reescriba el historial y no haga push después del cierre.
- No se entrega un ZIP como respuesta: el ZIP recibido es solo la plantilla. La entrega es el repositorio y su rama publicada. Cada punto vale 1,0 o 0,0, sin puntos parciales; se aceptan soluciones funcionalmente equivalentes.
