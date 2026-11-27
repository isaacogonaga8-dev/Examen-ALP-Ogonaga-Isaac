# 🧪 Casos de prueba · AulaLogic

**Leyenda de estado:** ✅ Aprobado · ❌ Fallido · ⬜ Pendiente

## 📊 Resumen

| Caso | Situación comprobada | Estado |
|---|---|---|
| CP01 | Registro correcto de un estudiante | ⬜ |
| CP02 | Intento de registrar un código duplicado | ⬜ |
| CP03 | Calificación fuera del rango permitido | ⬜ |
| CP04 | Promedio igual al límite de aprobación asignado | ⬜ |
| CP05 | Búsqueda de un estudiante existente | ⬜ |
| CP06 | Búsqueda de un estudiante inexistente | ⬜ |
| CP07 | Reporte sin estudiantes registrados | ⬜ |
| CP08 | Guardado y recuperación al reiniciar | ⬜ |

---

## CP01 · Registro correcto de un estudiante

| Campo | Detalle |
|---|---|
| **Requerimiento** | RF01 |
| **Precondición** | Programa iniciado, sin el código `E001` registrado |
| **Entrada** | Opción `1` → código `E001` → nombre `Ana Torres` → notas `15`, `18`, `12` |
| **Resultado esperado** | El sistema acepta los datos, agrega al estudiante a la lista y muestra un mensaje de registro exitoso. Al listarlo aparece con promedio `15,00` |
| **Resultado obtenido** | _…_ |
| **Estado** | ⬜ |

## CP02 · Código duplicado

| Campo | Detalle |
|---|---|
| **Requerimiento** | RF01 |
| **Precondición** | `E001` ya está registrado (CP01) |
| **Entrada** | Opción `1` → código `E001` |
| **Resultado esperado** | El sistema rechaza el código con un mensaje de que ya existe y solicita otro. No se crea un segundo registro con `E001` |
| **Resultado obtenido** | _…_ |
| **Estado** | ⬜ |

## CP03 · Calificación fuera del rango permitido

| Campo | Detalle |
|---|---|
| **Requerimiento** | RF01 |
| **Precondición** | Programa iniciado, código nuevo (por ejemplo `E002`) |
| **Entrada** | Opción `1` → código `E002` → nombre `Luis Pérez` → nota 1 = `25` (luego `-3`), después valores válidos `8`, `10`, `12` |
| **Resultado esperado** | Con `25` y con `-3` el sistema informa que la nota debe estar entre 0 y 20 y la solicita otra vez. Al ingresar valores válidos continúa y el registro se completa |
| **Resultado obtenido** | _…_ |
| **Estado** | ⬜ |

> **Prueba adicional recomendada:** ingresar letras en lugar de un número, para comprobar que el programa no se cierra inesperadamente.

## CP04 · Promedio igual al límite de aprobación

| Campo | Detalle |
|---|---|
| **Requerimiento** | RF02 |
| **Precondición** | Conocer el límite de tu variante (`L`) |
| **Entrada** | Un estudiante con tres notas cuya suma sea `3 × L`. Ejemplo con `L = 15`: `15`, `16`, `14` (suma 45, promedio 15,00). **Reemplaza por notas que correspondan a tu variante** |
| **Resultado esperado** | Promedio igual al límite y estado **APROBADO**, porque el límite es el promedio *mínimo* de aprobación |
| **Resultado obtenido** | _…_ |
| **Estado** | ⬜ |

**Referencia rápida de variantes:**

| Variante | A | B | C | D | E | F | G | H |
|---|---|---|---|---|---|---|---|---|
| Límite (`L`) | 11 | 12 | 13 | 14 | 15 | 16 | 17 | 18 |
| Suma de notas (`3 × L`) | 33 | 36 | 39 | 42 | 45 | 48 | 51 | 54 |

> **Prueba adicional recomendada:** un estudiante con promedio apenas por debajo del límite (por ejemplo, suma `3 × L − 1`) debe quedar **REPROBADO**. Esto confirma que el promedio no se calcula con división entera.

## CP05 · Búsqueda de un estudiante existente

| Campo | Detalle |
|---|---|
| **Requerimiento** | RF03 |
| **Precondición** | `E001` registrado con notas `15`, `18`, `12` |
| **Entrada** | Opción `3` → código `E001` |
| **Resultado esperado** | Se muestran código `E001`, nombre `Ana Torres`, calificaciones `15`, `18`, `12`, promedio `15,00`, nota máxima `18`, nota mínima `12` y el estado según tu límite |
| **Resultado obtenido** | _…_ |
| **Estado** | ⬜ |

## CP06 · Búsqueda de un estudiante inexistente

| Campo | Detalle |
|---|---|
| **Requerimiento** | RF03 |
| **Precondición** | El código `E999` no está registrado |
| **Entrada** | Opción `3` → código `E999` |
| **Resultado esperado** | Mensaje informativo indicando que el estudiante no existe. El programa vuelve al menú sin errores |
| **Resultado obtenido** | _…_ |
| **Estado** | ⬜ |

## CP07 · Reporte sin estudiantes registrados

| Campo | Detalle |
|---|---|
| **Requerimiento** | RF04 |
| **Precondición** | Lista vacía: sin registros y sin archivo previo (o archivo vacío) |
| **Entrada** | Opción `4` |
| **Resultado esperado** | Mensaje informativo de que no hay estudiantes registrados. No ocurre una división entre cero ni una excepción, y se regresa al menú |
| **Resultado obtenido** | _…_ |
| **Estado** | ⬜ |

## CP08 · Guardado y recuperación al reiniciar

| Campo | Detalle |
|---|---|
| **Requerimiento** | RF05 |
| **Precondición** | Al menos 2 o 3 estudiantes registrados en la sesión |
| **Entrada** | 1) Opción `5` (guardar) → 2) Opción `6` (salir) → 3) Ejecutar el programa de nuevo → 4) Opción `2` (listar) |
| **Resultado esperado** | Se crea o actualiza `datos/estudiantes.txt` con el formato `codigo;nombre;n1;n2;n3`. Al reiniciar, los estudiantes se cargan automáticamente, con sus notas correctas y con promedio y estado recalculados. Al guardar de nuevo, el archivo no contiene registros duplicados |
| **Resultado obtenido** | _…_ |
| **Estado** | ⬜ |


## 🧾 Conclusión

_Escribe aquí cuántas pruebas aprobaron, cuáles fallaron y qué corregiste._
