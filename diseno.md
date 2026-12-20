# Codec (nombre provisional)

## Qué es
Juego de vida online, asíncrono y futurista para Android y PC.
Cada jugador controla a un personaje que trabaja, gana dinero, compra cosas,
sube de estatus y se relaciona con otros jugadores.
Se juega en sesiones cortas: das una orden ("trabajar 2 horas"), cierras el juego
y el servidor calcula lo que ha pasado mientras no estabas.

**Inspiración:** Los Sims (necesidades y progreso), el rol de GTA (vida y estatus),
juegos de móvil asíncronos (sesiones cortas y temporizadores).

## Objetivo del proyecto
Aprender desarrollo full stack y programación de verdad. El juego es la excusa.
Prioridad: código bien hecho y entendido por encima de gráficos bonitos.

## Core loop
Trabajar → ganar dinero → comprar cosas → el personaje está más contento
→ sube de estatus y desbloquea trabajos mejores → trabajar en un trabajo mejor → …

## Recursos
| Recurso | Cómo sube | Cómo baja |
|---|---|---|
| Dinero | Trabajando. (Más adelante: invirtiendo) | Compras y gastos fijos diarios (alquiler y comida) |
| Felicidad (0-100) | Logros y compras | Decaimiento: baja con el tiempo si no haces nada interesante |
| Estatus | Socializando, logros, fama. Con felicidad alta sube más rápido | Baja poco a poco si estás inactivo |

## Reglas clave
- **El servidor manda:** todos los cálculos (dinero, felicidad, estatus, tiempos) los hace el servidor, nunca la app. Así se evitan trampas.
- **Tiempo real:** las acciones tardan tiempo de verdad (un turno de trabajo dura X horas).
- **Felicidad alta → mejores trabajos y más estatus.**

## Versión mínima (v1)
Lo mínimo para jugar 10 minutos:
- [ ] Registrarse e iniciar sesión
- [ ] Crear personaje
- [ ] 3 trabajos con duración y sueldo distintos (el mejor exige felicidad o estatus)
- [ ] Tienda con unos 5 objetos que suben la felicidad (incluye al menos una casa y un vehículo)
- [ ] La felicidad baja con el tiempo
- [ ] Gastos fijos diarios
- [ ] Logros básicos
- [ ] Pantalla de perfil (dinero, felicidad, estatus)
- [ ] Ranking de estatus (el primer toque online)

## Logros
| Logro | Cómo se consigue | Recompensa | Versión |
|---|---|---|---|
| Mi primera casa | Comprar tu primera casa | +20 felicidad | v1 |
| Mi primer vehículo | Comprar tu primer vehículo | +15 felicidad | v1 |

## Versiones siguientes
- **v2, panel de administración web:** ver y gestionar jugadores, crear objetos y trabajos.
- **v3, social:** ver perfiles de otros, amigos, chat; socializar sube el estatus.
- **v4, economía entre jugadores:** mercado de compraventa e inversiones.
- **v5, app Android y extras:** notificaciones, eventos de temporada.

## Ideas para el futuro
- Logro "Afecto máximo": llegar al nivel máximo de afecto con una persona (encajaría en v3, social)
- Logro "Adiós miedo": hacer tu primera inversión (encajaría en v4, economía)
- Actividades de ocio: pescar, alimentar a las palomas… con sus logros ("Pesca tu primer pez", "Alimenta por primera vez a las palomas")

## Qué voy a aprender con cada parte
| Parte | Tecnología | Qué practico |
|---|---|---|
| Lógica del juego | Java | Programación orientada a objetos, reglas, cálculos con fechas y tiempos |
| Servidor / API | Spring Boot | API REST, arquitectura por capas |
| Seguridad | Spring Security + JWT | Login, contraseñas cifradas, permisos (jugador / admin) |
| Base de datos | MySQL o PostgreSQL + JPA | Diseñar tablas, relaciones, consultas SQL |
| Concurrencia | Java + transacciones | Qué pasa si dos jugadores compran lo último a la vez |
| Tareas automáticas | Tareas programadas | Eventos, gastos diarios, reinicio del ranking |
| Pruebas | JUnit | Comprobar que las reglas funcionan |
| Frontend | TypeScript + Angular o React | Interfaz, componentes, llamar a la API |
| Despliegue | Git, GitHub, Docker | Control de versiones, poner el juego online |
| Móvil | Capacitor o Android nativo | App Android (se decide más adelante) |

## Pendiente de decidir
- [ ] Nombre definitivo del juego
- [ ] Describir la ambientación futurista (cómo es la ciudad, qué trabajos y qué objetos hay)
- [ ] Base de datos: MySQL o PostgreSQL
- [ ] Frontend: Angular o React
- [ ] Móvil: Capacitor o Android nativo
- [ ] Duración y sueldo de los 3 trabajos de la v1

## Arquitectura
Codec tiene tres piezas: app, servidor y base de datos.

- **App:** se encarga de la experiencia del jugador. Muestra la interfaz (pantallas, botones, animaciones) y envía peticiones al servidor. No decide nada.
- **Servidor:** programa en Java con Spring Boot. Decide y calcula todo. Se divide en tres capas:
  - **Controller:** recibe la petición y se la pasa al Service.
  - **Service:** aplica las reglas del juego (por ejemplo, comprobar si hay dinero suficiente antes de una compra).
  - **Repository:** lee y guarda los datos en la base de datos.
- **Base de datos:** recuerda toda la información del juego (jugadores, dinero, posesiones, logros).

**Comunicación:** la app y el servidor se hablan por HTTP. Con GET la app pide información y con POST pide hacer un cambio. Los datos viajan en formato JSON.

**Regla de seguridad:** nunca te fíes del cliente. La app solo envía lo mínimo (por ejemplo, qué objeto quiere comprar) y el servidor lo comprueba todo con sus propios