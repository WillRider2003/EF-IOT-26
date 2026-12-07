# Examen Final – Servicios y Aplicaciones para IoT (2026-1) · Solución comentada

API de Recursos Humanos con **microservicios Spring Boot** (Eureka + Gateway + Feign).
Todo el código lleva comentarios; los lugares que en el proyecto base eran `xxxx` están marcados con **`[EXAMEN]`**
(en IntelliJ: `Ctrl+Shift+F` → buscar `[EXAMEN]`).

> Proyectos **Maven** (`pom.xml`), Java 17, Spring Boot 4.1.0 / Spring Cloud 2025.1.2, tal como vienen en el zip base.
> Abrir cada carpeta como proyecto Maven en IntelliJ IDEA.

## Arquitectura

```
Cliente → Gateway :8080 ──► Discovery (Eureka) :8761
              │                    ▲ (todos se registran)
              ├──► service-buscar-hr :8044 ──(Feign)──► service-employee-hr :8074 ──► MySQL "hr"
              └──────────────────────────────────────► service-employee-hr :8074
```

| Proyecto | `spring.application.name` | Puerto |
|---|---|---|
| `EF_2026_1_Discovery` (nuevo, no venía en el base) | discovery | 8761 |
| `EF_2026_1_Service_Listar` | service-employee-hr | 8074 |
| `EF_2026_1_Service_Buscar` | service-buscar-hr | 8044 |
| `EF_2026_1_APIGateway` | api-gateway | 8080 |

## Orden de arranque
1. MySQL con la BD `hr` (`Base_de_datos_HR_2026_1.sql`) y ajustar usuario/clave en `Service_Listar/.../application.yml`
2. **Discovery** → http://localhost:8761
3. **Service_Listar**
4. **Service_Buscar**
5. **Gateway** (esperar ~30 s a que los servicios aparezcan en Eureka)

Pruebas listas en [`pruebas.http`](pruebas.http).

## Qué se completó en cada proyecto

### Service_Listar
| Archivo | Blanco → solución |
|---|---|
| `EmployeeController` | `@xxxxxxxxxxx` → `@RestController` |
| | `@RequestMapping("xxxx")` → `@RequestMapping("/rh/empleado")` |
| | `xxxxxxxxx String ordercolum` → `@PathVariable("ordercolum") String ordercolum` |
| | `employeeRepository.xxxxxxx(Sort...)` → `findAll(Sort.by(...))` |
| | `employeeRepository.xxxxxxx;` → `findAll();` |
| | `xxxxxxxxxxxxxx Integer id` → `@PathVariable("id") Integer id` |
| `application.yml` | `server.port` → `8074`; usuario/clave de MySQL → los tuyos |

### Service_Buscar
| Archivo | Blanco → solución |
|---|---|
| `ServiceBuscarClient` | `@FeignClient(name = )` → `name = "service-employee-hr"`; `public ServiceBuscarClient` → `public interface ...`; `@GetMapping("")` → `"/rh/empleado/ordenarpor/{ordercolum}"`; `String listar()` → `listar(@PathVariable("ordercolum") String ordercolum)` |
| `BuscarController` | `serviceBuscarClient.xxxx(item_b)` → `listar(item_b)`; `gson.toJson(xxxx)` → `gson.toJson(buscarempleado)` |
| `application.yml` | `server.port` → `8044` |

### APIGateway
- `pom.xml`: faltaban `spring-cloud-starter-gateway-server-webflux` y `spring-cloud-starter-netflix-eureka-client`.
- `application.yml`: las 5 rutas de la Sección C (`lb://nombre-servicio` + `Path` + `Method` + `SetPath`/`RewritePath`).

## Diferencias entre el enunciado y el código base (revisar en el examen)
1. **Búsqueda sin distinguir mayúsculas/minúsculas** – el base usaba `indexOf(item_a) == 0` (sí distingue). Se cambió a `toLowerCase().startsWith(...)` y se protege contra `null`.
2. **Orden descendente** – el texto de la Sección B dice *descendente*, pero el JSON de ejemplo sale ascendente (Britney → Bruce). Se siguió el texto: `Collections.reverse(...)` en `BuscarController`. Si piden ascendente, borrar esa línea.
3. **POST registrar** – el base responde `201 CREATED`; el enunciado dice `200 OK`. Se dejó el base (comentario en el código con cómo cambiarlo).

## Errores típicos
- El `name` del `@FeignClient` y el `lb://...` del Gateway deben ser **exactamente** el `spring.application.name` del otro servicio.
- Falta `@EnableFeignClients` → el cliente Feign no se crea (ya está en `EFBuscar20252Application`).
- En `application.yml` del Gateway, `${grupo}` debe escribirse `$\{grupo}`.
- `@PathVariable("nombre")` siempre con el nombre explícito.
- `mvn package` ejecuta `contextLoads()`, que necesita MySQL y Eureka arriba; desde el IDE (Run) no hay problema.
