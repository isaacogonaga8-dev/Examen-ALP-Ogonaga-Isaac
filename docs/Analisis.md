# 📋 Análisis del problema · AulaLogic


## 1. Descripción del problema

La Universidad Técnica de Ambato necesita un sistema por consola que permita **registrar, consultar, procesar y almacenar** las calificaciones de los estudiantes de una asignatura. Los datos deben **conservarse** al cerrar el programa y el sistema debe generar **indicadores de rendimiento** del curso.

## 2. Objetivo

Construir una aplicación en Java que integre estructuras de control, métodos, POO, arreglos, `ArrayList` y archivos de texto para gestionar el rendimiento académico de un curso.

---

## 3. Análisis de entrada, proceso y salida

### 3.1 Entradas

| Dato | Tipo | Origen | Validación |
|---|---|---|---|
| Opción del menú | `int` | Teclado | Debe estar entre 1 y 6; si es inválida o no numérica, se informa y se repite el menú |
| Código del estudiante | `String` | Teclado | No vacío, sin `;`, no repetido |
| Nombre completo | `String` | Teclado | No vacío, sin `;` |
| Calificación 1, 2 y 3 | `int` | Teclado | Entre 0 y 20; si es incorrecta, se solicita de nuevo |
| Código a buscar | `String` | Teclado | Se compara con los códigos registrados |
| Registros previos | Texto | `datos/estudiantes.txt` | Una línea por estudiante, campos separados por `;` |

### 3.2 Proceso

1. **Cargar** los registros del archivo al iniciar (si no existe, comenzar con lista vacía).
2. **Mostrar el menú** y repetirlo hasta que se elija la opción 6.
3. **Registrar:** validar código y nombre, validar cada nota, crear el `Estudiante` y agregarlo al `ArrayList`.
4. **Procesar** por estudiante:
   - `promedio = (nota1 + nota2 + nota3) / 3.0` (división real, no entera)
   - `nota máxima` y `nota mínima` mediante recorrido del arreglo
   - `estado = APROBADO` si `promedio >= LIMITE_APROBACION`, de lo contrario `REPROBADO`
5. **Buscar** por código recorriendo la lista.
6. **Generar reporte** con acumuladores y contadores, y ordenar por promedio de mayor a menor.
7. **Guardar** la lista completa, reescribiendo el archivo.

### 3.3 Salidas

| Salida | Descripción |
|---|---|
| Menú | Opciones 1 a 6 |
| Confirmaciones y errores | Mensajes de registro exitoso, código duplicado, nota fuera de rango, opción inválida, etc. |
| Listado de estudiantes | Código, nombre, notas, promedio y estado |
| Ficha de consulta | Código, nombre, calificaciones, promedio, máxima, mínima y estado; o aviso de que no existe |
| Reporte académico | Ver sección 5 |
| Archivo `datos/estudiantes.txt` | Registros persistentes |

---

## 4. Variables y constantes principales

| Elemento | Tipo | Uso |
|---|---|---|
| `LIMITE_APROBACION` | `static final int` | Promedio mínimo de aprobación según la variante asignada |
| `NOTA_MINIMA` / `NOTA_MAXIMA` | `static final int` | Rango permitido de calificaciones (0 y 20) |
| `NUM_NOTAS` | `static final int` | Cantidad de calificaciones por estudiante (3) |
| `codigo`, `nombre` | `String` | Datos del estudiante |
| `notas` | `int[]` | Las tres calificaciones |
| `estudiantes` | `ArrayList<Estudiante>` | Colección dinámica de estudiantes |
| `opcion` | `int` | Selección del menú |
| `suma`, `contAprobados`, `contReprobados` | `double` / `int` | Acumuladores y contadores del reporte |

---

## 5. Indicadores del reporte académico

| Indicador | Cálculo |
|---|---|
| Total de estudiantes | `estudiantes.size()` |
| Aprobados / reprobados | Contadores según el estado de cada estudiante |
| Promedio general del curso | Suma de promedios ÷ total de estudiantes |
| Porcentaje de aprobados | `(aprobados / total) × 100` |
| Promedio más alto y más bajo | Recorrido con comparación; en empate se muestra el primero registrado |
| Estudiantes bajo el promedio general | Recorrido que compara cada promedio con el promedio general |
| Listado ordenado | Orden descendente por promedio |

---

## 6. Restricciones y casos especiales

- **Lista vacía:** el reporte debe mostrar un mensaje informativo y **no** dividir entre cero.
- **Promedio igual al límite:** se considera **APROBADO**, porque el límite es el promedio *mínimo* de aprobación.
- **Código duplicado:** se rechaza y se solicita otro.
- **Punto y coma:** se prohíbe en código y nombre, porque es el separador del archivo.
- **Archivo inexistente:** no es un error fatal; el sistema inicia con lista vacía.
- **Líneas corruptas en el archivo:** se controlan con `try-catch` para que el programa no finalice inesperadamente.
- **Opción de menú inválida:** se informa y se vuelve a mostrar el menú.
- **Persistencia sin duplicados:** al guardar se reescribe el archivo completo.
- **Promedio y estado:** no se almacenan; se recalculan desde las notas recuperadas.

---

## 7. Diseño propuesto

| Clase | Responsabilidad |
|---|---|
| `Estudiante` | Atributos privados (`codigo`, `nombre`, `notas`), constructor, getters, `calcularPromedio()`, `obtenerNotaMaxima()`, `obtenerNotaMinima()`, `obtenerEstado()` |
| `GestionAcademica` | Administra el `ArrayList<Estudiante>`: registrar, validar código, buscar, listar, generar indicadores y ordenar |
| `GestorArchivos` | Guardar y leer `datos/estudiantes.txt`, reconstruir objetos y controlar excepciones de E/S |
| `Main` | Menú, captura de opciones y coordinación de las demás clases |

---

## 8. Algoritmo general (pseudocódigo)

```text
INICIO
    estudiantes ← GestorArchivos.cargar()
    REPETIR
        mostrar menú
        leer opción
        SEGÚN opción
            1: registrar estudiante
            2: listar estudiantes
            3: buscar estudiante por código
            4: generar reporte académico
            5: guardar registros
            6: guardar registros y salir
            OTRO: mostrar "Opción inválida"
    HASTA opción = 6
FIN
```

```text
REGISTRAR ESTUDIANTE
    REPETIR leer código HASTA que sea válido (no vacío, sin ";", no repetido)
    REPETIR leer nombre HASTA que sea válido (no vacío, sin ";")
    PARA i ← 0 HASTA 2
        REPETIR leer notas[i] HASTA que 0 ≤ notas[i] ≤ 20
    crear Estudiante y agregarlo a la lista
```

```text
REPORTE ACADÉMICO
    SI la lista está vacía ENTONCES
        mostrar "No hay estudiantes registrados"
    SINO
        recorrer la lista acumulando promedios y contando aprobados/reprobados
        determinar mayor y menor promedio
        promedio general ← suma / total
        porcentaje aprobados ← aprobados / total × 100
        mostrar estudiantes con promedio < promedio general
        ordenar por promedio de mayor a menor y mostrar el listado
```

---

## 9. Prueba de escritorio

Cálculo de los datos del formato de ejemplo del enunciado. El estado depende de la variante: se aprueba si `promedio >= LIMITE_APROBACION`.

| Código | Notas | Suma | Promedio | Máx. | Mín. |
|---|---|---|---|---|---|
| E001 | 15, 18, 12 | 45 | 15,00 | 18 | 12 |
| E002 | 8, 10, 12 | 30 | 10,00 | 12 | 8 |
| E003 | 20, 18, 19 | 57 | 19,00 | 20 | 18 |

**Indicadores del conjunto:** promedio general = (15 + 10 + 19) ÷ 3 = **14,67**

**Ejemplo con límite = 15:** E001 → APROBADO (igual al límite), E002 → REPROBADO, E003 → APROBADO. Aprobados = 2, reprobados = 1, porcentaje de aprobados = 66,67 %. Mayor promedio: E003. Menor promedio: E002. Bajo el promedio general: E002. Orden: E003, E001, E002.

> Para tu variante, reemplaza el límite y recalcula los estados y el porcentaje.

---

## 10. Datos de prueba propios

_Incluye aquí tus datos, con al menos un estudiante cuyo promedio sea exactamente igual al límite de tu variante._

| Código | Nombre | Notas | Promedio | Estado |
|---|---|---|---|---|
| _…_ | _…_ | _…_ | _…_ | _…_ |
