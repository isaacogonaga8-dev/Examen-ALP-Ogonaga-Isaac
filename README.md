<div align="center">

# 🎓 AulaLogic

### Sistema de seguimiento del rendimiento académico

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Consola](https://img.shields.io/badge/Interfaz-Consola-4D4D4D?style=for-the-badge&logo=gnometerminal&logoColor=white)
![POO](https://img.shields.io/badge/Paradigma-POO-2E7D32?style=for-the-badge)
![Estado](https://img.shields.io/badge/Estado-Examen%20ALP-1565C0?style=for-the-badge)

**Universidad Técnica de Ambato**
Facultad de Ingeniería en Sistemas, Electrónica e Industrial · Carrera de Ingeniería de Software

</div>

---

## 👤 1. Identificación

| Campo | Detalle |
|---|---|
| **Estudiante** | _Apellido Nombre_ |
| **Asignatura** | Algoritmos y Lógica de Programación |
| **Nivel / Modalidad** | Primero / Individual |
| **Examen** | Práctico Integrador (120 min · 2,00 puntos) |
| **Variante asignada** | _A–H_ |
| **Promedio mínimo de aprobación** | _11–18 (según variante)_ |
| **Fecha** | _dd/mm/aaaa_ |

---

## 📌 2. Descripción del problema

La Universidad Técnica de Ambato necesita un sistema que permita **registrar, consultar, procesar y almacenar** las calificaciones de los estudiantes de una asignatura.

AulaLogic funciona por **consola**, **conserva los registros** después de cerrar el programa y genera **indicadores del rendimiento académico** del curso.

### Análisis: entrada → proceso → salida

| Entrada | Proceso | Salida |
|---|---|---|
| Código, nombre y 3 calificaciones por estudiante | Validación, promedio, máximo, mínimo, estado académico, ordenamiento e indicadores | Fichas de estudiantes, reporte académico y archivo `datos/estudiantes.txt` |
| Opción del menú | Control del flujo con ciclo y selección | Mensajes informativos o de error |
| Código a buscar | Búsqueda en la lista | Datos del estudiante o aviso de que no existe |

> El análisis completo está en [`docs/Analisis.md`](docs/Analisis.md).

---

## ✨ 3. Funcionalidades

Marca con `x` lo que realmente quedó implementado.

- [ ] **RF01 · Registro de estudiantes** con validación de código único, campos no vacíos, sin `;` y notas entre 0 y 20
- [ ] **RF02 · Procesamiento:** promedio (sin división entera), nota máxima, nota mínima y estado `APROBADO` / `REPROBADO`
- [ ] **RF03 · Consulta** por código, con mensaje si no existe
- [ ] **RF04 · Reporte académico**
  - [ ] Total de estudiantes, aprobados y reprobados
  - [ ] Promedio general y porcentaje de aprobados
  - [ ] Promedio más alto y más bajo
  - [ ] Estudiantes por debajo del promedio general
  - [ ] Listado ordenado de mayor a menor promedio
  - [ ] Control de lista vacía y de división entre cero
- [ ] **RF05 · Persistencia** en archivo con `FileWriter`/`BufferedWriter` y `FileReader`/`BufferedReader`
  - [ ] Recuperación automática al iniciar
  - [ ] Manejo de archivo inexistente y de errores con `try-catch`
  - [ ] Actualización completa sin duplicar registros
- [ ] **Menú** que se repite hasta elegir la opción 6, guarda antes de salir y controla opciones inválidas

---

## 🖥️ 4. Menú principal

```text
=====================================
SISTEMA AULALOGIC
=====================================
1. Registrar estudiante
2. Listar estudiantes
3. Buscar estudiante
4. Generar reporte academico
5. Guardar registros
6. Salir
=====================================
Seleccione una opcion:
```

---

## 🧱 5. Arquitectura

```mermaid
classDiagram
    class Main {
        +main(String[] args)
    }
    class Estudiante {
        -String codigo
        -String nombre
        -int[] notas
        +calcularPromedio()
        +obtenerNotaMaxima()
        +obtenerNotaMinima()
        +obtenerEstado()
    }
    class GestionAcademica {
        -ArrayList~Estudiante~ estudiantes
        +registrar()
        +buscar()
        +listar()
        +generarReporte()
        +ordenarPorPromedio()
    }
    class GestorArchivos {
        +guardar()
        +cargar()
    }
    Main --> GestionAcademica
    Main --> GestorArchivos
    GestionAcademica "1" o-- "*" Estudiante
    GestorArchivos ..> Estudiante
```

| Clase | Responsabilidad |
|---|---|
| `Estudiante` | Representa a un estudiante y calcula sus datos académicos |
| `GestionAcademica` | Administra la lista, valida códigos, busca, ordena y genera indicadores |
| `GestorArchivos` | Guarda y lee los registros, y controla errores de entrada/salida |
| `Main` | Presenta el menú, captura opciones y coordina las clases |

---

## 🗂️ 6. Estructura del repositorio

```text
Examen-ALP-Apellido-Nombre/
├── README.md
├── src/
│   ├── Main.java
│   ├── Estudiante.java
│   ├── GestionAcademica.java
│   └── GestorArchivos.java
├── datos/
│   └── estudiantes.txt
├── docs/
│   ├── Analisis.md
│   └── CasosDePrueba.md
└── evidencias/
    └── Ejecucion.png
```

---

## ⚙️ 7. Compilación y ejecución

**Requisitos:** JDK 17 o superior (`java -version` para comprobarlo).

Ejecuta los comandos **desde la raíz del repositorio**, para que la carpeta `datos/` se encuentre correctamente.

```bash
# 1. Clonar el repositorio
git clone https://github.com/<usuario>/Examen-ALP-Apellido-Nombre.git
cd Examen-ALP-Apellido-Nombre

# 2. Compilar
javac -d out src/*.java

# 3. Ejecutar
java -cp out Main
```

En Windows (PowerShell), si `src/*.java` no se expande, usa:

```powershell
javac -d out (Get-ChildItem src\*.java)
java -cp out Main
```

---

## 💾 8. Formato del archivo de datos

Archivo: `datos/estudiantes.txt` · un registro por línea · campos separados por `;`

```text
E001;Ana Torres;15;18;12
E002;Luis Pérez;8;10;12
E003;Marta Ruiz;20;18;19
```

| Posición | Campo | Tipo |
|---|---|---|
| 1 | Código | `String` |
| 2 | Nombre completo | `String` |
| 3–5 | Calificaciones 1, 2 y 3 | `int` |

El promedio y el estado **no se guardan**: se recalculan al cargar las notas.

---

## 🧪 9. Casos de prueba

Detalle completo en [`docs/CasosDePrueba.md`](docs/CasosDePrueba.md).

| Caso | Situación | Estado |
|---|---|---|
| CP01 | Registro correcto de un estudiante | ⬜ |
| CP02 | Intento de registrar un código duplicado | ⬜ |
| CP03 | Calificación fuera del rango permitido | ⬜ |
| CP04 | Promedio igual al límite de aprobación asignado | ⬜ |
| CP05 | Búsqueda de un estudiante existente | ⬜ |
| CP06 | Búsqueda de un estudiante inexistente | ⬜ |
| CP07 | Reporte sin estudiantes registrados | ⬜ |
| CP08 | Guardado y recuperación al reiniciar | ⬜ |

> Cambia ⬜ por ✅ (aprobado) o ❌ (fallido) tras ejecutar cada prueba.

---

## 📸 10. Evidencia de ejecución

![Ejecución de AulaLogic](evidencias/Ejecucion.png)

---

## 🔀 11. Control de versiones

| # | Fase | Commit sugerido |
|---|---|---|
| 1 | Análisis y estructura inicial | `docs: análisis del problema y estructura base del proyecto` |
| 2 | Clases y registro | `feat: clases Estudiante y GestionAcademica con registro y validaciones` |
| 3 | Procesamiento y persistencia | `feat: reporte académico y guardado/lectura de archivos` |
| 4 | Pruebas y documentación final | `docs: casos de prueba, evidencias y README` |

---

## ⚠️ 12. Limitaciones

_Escribe aquí las limitaciones reales de tu solución. Si no hay, indícalo._

- _Ejemplo: no permite editar ni eliminar estudiantes ya registrados._
- _Ejemplo: si dos estudiantes empatan en promedio máximo o mínimo, se muestra el primero registrado._

---

## 🛠️ 13. Tecnologías y conceptos aplicados

`Java` · `Variables y tipos de dato` · `if / else / switch` · `for / while / do-while` · `Métodos` · `Clases y objetos` · `Encapsulamiento` · `Arreglos` · `ArrayList` · `Búsqueda y ordenamiento` · `Archivos` · `Excepciones` · `Git y GitHub`

---

<div align="center">

**Universidad Técnica de Ambato · Ingeniería de Software · Algoritmos y Lógica de Programación**

Hecho por _Apellido Nombre_

</div>
