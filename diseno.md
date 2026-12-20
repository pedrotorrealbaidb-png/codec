# Codec (nombre provisional)

## Qué es
Juego de vida online, asíncrono Y futurista para Android y PC.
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
| Dinero | Trabajando. (Más adelante: invirtiendo) | Compras y gastos fijos (PROPUESTA: alquiler y comida diarios) |
| Felicidad (0-100) | Logros y compras | Decaimiento: baja con el tiempo si no haces nada interesante |
| Estatus | Socializando, logros, fama. Con felicidad alta sube más rápido | Baja poco a poco si estás inactivo |

## Reglas clave
- **El servidor manda:** todos los cálculos (dinero, tiempos) los hace el servidor, nunca la app. Así se evitan trampas.
- **Tiempo real:** las acciones tardan tiempo de verdad (un turno de trabajo dura X horas).
- **Felicidad alta → mejores trabajos y más estatus.**

## Versión mínima (v1)
Lo mínimo para jugar 10 minutos:
- [ ] Registrarse e iniciar sesión
- [ ] Crear personaje
- [ ] 3 trabajos con duración y sueldo distintos (el mejor exige felicidad o estatus)
- [ ] Tienda con unos 5 objetos que suben la felicidad
- [ ] La felicidad baja con el tiempo
- [ ] Pantalla de perfil (dinero, felicidad, estatus)
- [ ] Ranking de estatus (el primer toque online)

## Versiones siguientes
- **v2, panel de administración web:** ver y gestionar jugadores, crear objetos y trabajos.
- **v3, social:** ver perfiles de otros, amigos, chat; socializar sube el estatus.
- **v4, economía entre jugadores:** mercado de compraventa e inversiones.
- **v5, app Android y extras:** notificaciones, eventos de temporada.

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

## Logros
- Mi primera casa
- Mi primer vehiculo

## Ideas para el futuro
- Llega el nivel maximo de afecto con una persona
- Adios miedo ( tu primera inversion)
- Pesca tu primer pez
- Alimenta por primera vez a las palomas
## Pendiente de decidir

- [x] Ambientación: futurista
- [x] Gastos fijos
- [x] Cómo baja el estatus
- [x] Qué cuenta como "logro"