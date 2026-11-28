# Guion para el video — Situación Evaluativa 2 (Presentación)

**Idea central:** explicar **qué se conecta con qué**, de forma general. No hace falta detallar incidencias pasadas: se muestra el estado final y se argumenta cómo está construido.

**Tiempo sugerido:** 8 min de aplicación + **5 min de código** (≈35 s por criterio). Total ≈ 13 min.

---

## Mapa rápido para repetir en voz alta

> "El navegador carga el **frontend React** en el puerto 5173. Ese frontend usa **Axios** para hablar con el **API Gateway** en el puerto 9000. El gateway enruta cada petición a uno de los cuatro **microservicios Spring Boot**: usuarios, catálogo, pedidos y pagos. Cada microservicio tiene su propia base de datos **PostgreSQL** en Docker, se registra en **Eureka** y el login se hace con **JWT**. Esa es la conexión completa: React → Axios → Gateway → Microservicio → PostgreSQL."

---

## 1. Demo de la aplicación (0:00 – 8:00)

| Tiempo | Pantalla | Frase breve |
|---|---|---|
| 0:00 | Portada | "Esta es la tienda: catálogo, ofertas, categorías, blog y contacto." |
| 1:00 | Login como cliente | "Ingresamos como cliente; el sistema reconoce el rol y muestra solo las opciones del cliente." |
| 2:00 | Catálogo → filtro por categoría → detalle → carrito | "Los productos y las categorías se cargan desde el backend." |
| 3:00 | Checkout y pago | "Completamos despacho y método de pago; la compra se registra como pedido." |
| 4:00 | Perfil → Mis pedidos → boleta | "El cliente revisa sus compras y el detalle de cada boleta." |
| 5:00 | Admin → Productos → editar → Guardar | "El administrador administra el catálogo." |
| 6:00 | Admin → Boletas → Reportes | "Visualiza las ventas, exporta CSV y PDF." |
| 7:00 | Dueño → Usuarios → editar → Cerrar sesión | "El dueño administra usuarios; al cerrar sesión termina la sesión segura." |

---

## 2. Criterios del rubro: qué decir y qué archivo mostrar

> Abrir los archivos con `Ctrl + P`. Señalar 2 o 3 líneas con el mouse. **No leer en voz alta.**

### IE1.1.2 — HTML + CSS actual (5 %) · ~35 s

**Mostrar:** `Frontend-React/index.html` → `src/components/layout/Layout.tsx` → `src/estilos.css`

> "La aplicación usa **HTML5** con una estructura semántica: `header`, `main`, `nav` y `footer` en el layout. El estilo se apoya en **Bootstrap 5**, la versión actual, más una hoja propia `estilos.css` con variables de color. Las clases `container`, `row` y `col-*` hacen el diseño adaptable a celular, tablet y escritorio."

---

### IE1.2.2 — Validación de formularios (5 %) · ~35 s

**Mostrar:** `src/utils/validaciones.ts` → `src/pages/Registro.tsx` → `src/pages/Checkout.tsx`

> "Los formularios usan elementos apropiados: `label`, inputs de tipo `email`, `number` y `date`, `required`, `maxLength` y `noValidate` para controlar la validación en **JavaScript**. En `validaciones.ts` están las reglas de correo, contraseña, RUN y montos; cuando algo no cumple se muestra una alerta al usuario. Así evitamos enviar datos inválidos al backend."

---

### IE3.2.1 — Repositorio colaborativo (7 %) · ~35 s

**Mostrar:** terminal con `git log --oneline` y el repo en GitHub

> "Trabajamos con **Git y GitHub** en la rama `ojala_funcione`. Cada hito quedó registrado con un commit: la conexión con Axios, las pruebas unitarias, los ajustes de pedidos y la documentación. Eso permite ver la evolución del trabajo y colaborar sin perder cambios."

*Commits para mostrar (si preguntan):* `Axios`, `pruebas unitarias`, `conexion de pedidos`, `docs guion`.

---

### IE2.1.2 — Frontend con JS y responsividad (9 %) · ~40 s

**Mostrar:** `src/App.tsx` → `src/components/common/ProductCard.tsx` → `src/components/layout/AdminLayout.tsx`

> "El frontend está construido con **React 18 y TypeScript** usando Vite. Está dividido en componentes reutilizables —tarjetas, tablas, navbar— y usa **React Router** para las rutas. La responsividad se logra con el sistema de grillas de Bootstrap: una tarjeta ocupa 12 columnas en celular, 6 en tablet y 4 en escritorio; en el panel administrativo el menú se colapsa en un offcanvas."

---

### IE3.2.2 — Proceso de testeo (7 %) · ~35 s

**Mostrar:** `karma.conf.cjs` → `src/api/pedidos.spec.ts` → `docs/DOCUMENTO_COBERTURA_TESTING.md`

> "Para el testeo usamos **Jasmine y Karma** con Chrome Headless. Tenemos 34 pruebas unitarias que cubren validaciones, formato, filtros, el adaptador de pedidos y componentes con manipulación del DOM. Cada prueba sigue la estructura preparar–actuar–verificar, y el reporte de cobertura se genera automáticamente. Los comandos son `npm test` y `npm run test:watch`."

---

### IE3.1.2 — Framework backend + base de datos (10 %) · ~40 s

**Mostrar:** `Backend/pom.xml` → `Backend/ms-pedidos/src/main/resources/application.yml` → `Backend/docker-compose.yml`

> "El backend es un proyecto multi-módulo con **Spring Boot 4.1** y Spring Cloud. Cada microservicio usa **Spring Data JPA** y se conecta a su propia base **PostgreSQL** en el puerto 5433, levantada con Docker Compose. Hibernate crea las tablas a partir de las entidades y los scripts SQL cargan los datos iniciales. Eureka registra los servicios y el gateway expone las rutas."

---

### IE3.2.2 — Integración REST entre backend y frontend (9 %) · ~40 s

**Mostrar:** `src/api/client.ts` → `src/api/pedidos.ts` → `Backend/.../PedidoController.java` → `docs/DOCUMENTO_APIS_E_INTEGRACION.md`

> "La comunicación es **REST**: el gateway en el puerto 9000 enruta `/api/v1/**` hacia el microservicio correspondiente. Desde el frontend, Axios realiza lecturas, creaciones, actualizaciones y eliminaciones con `GET`, `POST`, `PUT`, `PATCH` y `DELETE`. Los datos que devuelve el backend se adaptan a los tipos que usa la interfaz, por eso el pedido se ve igual en el checkout y en el historial."

---

### IE3.3.2 — Autenticación y autorización (8 %) · ~40 s

**Mostrar:** `src/context/AuthContext.tsx` → `src/components/common/RutaProtegida.tsx` → `Backend/ms-usuarios/.../security/SecurityConfig.java`

> "El login valida la contraseña con **BCrypt** y emite un **JWT** que incluye el rol. Ese token viaja en cada petición y el backend decide qué operaciones permite según el rol: cliente, administrador o dueño. En el frontend, las rutas de administración están protegidas y el menú muestra solo las opciones permitidas. Si el token expira o es inválido, se cierra la sesión y vuelve al login."

---

## 3. Cierre (12:50 – 13:10)

> "En resumen: React consume la API REST del gateway, los microservicios persisten en PostgreSQL, la autenticación con JWT restringe el acceso y el proceso de testeo verifica el frontend. Toda la documentación —APIs, integración, cobertura y manual de usuario— está en la carpeta `docs/`. Eso concluye nuestra presentación."

---

## Orden exacto de archivos en VS Code

1. `Frontend-React/index.html` + `src/estilos.css`
2. `Frontend-React/src/utils/validaciones.ts` + `src/pages/Checkout.tsx`
3. Terminal: `git log --oneline`
4. `Frontend-React/src/App.tsx` + `src/components/common/ProductCard.tsx`
5. `Frontend-React/karma.conf.cjs` + `src/api/pedidos.spec.ts`
6. `Backend/pom.xml` + `Backend/docker-compose.yml`
7. `Frontend-React/src/api/client.ts` + `src/api/pedidos.ts`
8. `Frontend-React/src/context/AuthContext.tsx` + `src/components/common/RutaProtegida.tsx`

**Tip:** si el profesor pide profundizar en uno, el archivo estrella es `src/api/pedidos.ts`: ahí se ve la conexión entre el DTO del backend y el tipo del frontend.
