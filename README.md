# Búsqueda de Rutas en Matriz con Stream API

Este proyecto implementa algoritmos de búsqueda de rutas en matrices usando **Stream API de Java** y técnicas de programación funcional. El proyecto demuestra la manipulación avanzada de estructuras de datos usando las librerías modernas de Java.

## 🎯 Objetivos del Proyecto

- **Transformar, filtrar, reducir y mapear** arreglos y colecciones usando Stream API
- **Sustituir código imperativo por funciones declarativas**
- **Experimentar con métodos propios del lenguaje** para trabajar con estructuras de datos
- **Implementar algoritmos DFS y BFS** para búsqueda de rutas en matrices
- **Demostrar operaciones funcionales** como `filter()`, `map()`, `reduce()`, `collect()`

## 🏗️ Estructura del Proyecto

```
src/
├── main/java/com/rutas/matriz/
│   ├── Celda.java                    # Representación de una celda del mapa
│   ├── BuscadorRutas.java           # Algoritmos de búsqueda con Stream API
│   ├── GeneradorMapas.java          # Utilidades para generar mapas
│   └── Main.java                     # Clase principal con demostraciones
└── test/java/com/rutas/matriz/
    ├── BuscadorRutasTest.java        # Pruebas para búsqueda de rutas
    └── GeneradorMapasTest.java       # Pruebas para generación de mapas
```

## 🚀 Características Principales

### Algoritmos de Búsqueda
- **DFS (Depth-First Search)** - Búsqueda en profundidad
- **BFS (Breadth-First Search)** - Búsqueda en anchura
- **Búsqueda de todas las rutas posibles**
- **Ruta más corta y más larga**

### Operaciones con Stream API
- **Filtrado**: `filter()` para obtener celdas específicas
- **Mapeo**: `map()` para transformar datos
- **Reducción**: `reduce()` para operaciones de agregación
- **Recolección**: `collect()` para agrupar y organizar datos
- **Ordenamiento**: `sorted()` para ordenar colecciones
- **Agrupación**: `groupingBy()` para clasificar datos

### Tipos de Celdas
- **LIBRE** - Celda transitable
- **OBSTACULO** - Celda bloqueada
- **INICIO** - Punto de partida
- **FINAL** - Punto de destino

## 📊 Ejemplos de Uso de Stream API

### Obtener Celdas Transitables
```java
List<Celda> celdasTransitables = Arrays.stream(mapa)
    .flatMap(Arrays::stream)
    .filter(Celda::esTransitable)
    .collect(Collectors.toList());
```

### Agrupar Celdas por Tipo
```java
Map<Celda.TipoCelda, List<Celda>> celdasPorTipo = celdasTransitables.stream()
    .collect(Collectors.groupingBy(Celda::getTipo));
```

### Obtener Estadísticas
```java
Map<Celda.TipoCelda, Long> conteos = Arrays.stream(mapa)
    .flatMap(Arrays::stream)
    .collect(Collectors.groupingBy(
        Celda::getTipo,
        Collectors.counting()
    ));
```

## 🛠️ Requisitos

- **Java 11** o superior
- **Maven 3.6** o superior
- **JUnit 5** (incluido en las dependencias)

## 🏃‍♂️ Compilación y Ejecución

### Compilar el proyecto
```bash
mvn compile
```

### Ejecutar las pruebas
```bash
mvn test
```

### Ejecutar el programa principal
```bash
mvn exec:java -Dexec.mainClass="com.rutas.matriz.Main"
```

### Compilar y ejecutar en un solo paso
```bash
mvn clean compile exec:java -Dexec.mainClass="com.rutas.matriz.Main"
```

## 📈 Ejemplo de Salida

```
=== BÚSQUEDA DE RUTAS EN MATRIZ CON STREAM API ===
==================================================

1. GENERANDO MAPA DE EJEMPLO...
=== MAPA ===
S....
.###.
..#..
..#..
....E

2. DEMOSTRACIÓN DE STREAM API...
================================

Estadísticas del mapa:
  Total celdas: 25
  Celdas libres: 19
  Obstáculos: 4
  Celdas transitables: 21

3. BÚSQUEDA DE RUTAS...
======================

Búsqueda en Profundidad (DFS):
Ruta encontrada con 9 pasos
=== MAPA CON RUTA ===
S*...
.###.
.*#..
.*#..
....E*

Búsqueda en Anchura (BFS):
Ruta encontrada con 9 pasos
=== MAPA CON RUTA ===
S*...
.###.
.*#..
.*#..
....E*
```

## 🧪 Pruebas Unitarias

El proyecto incluye pruebas completas que cubren:

- ✅ **Búsqueda DFS y BFS**
- ✅ **Validación de mapas**
- ✅ **Generación de mapas aleatorios**
- ✅ **Operaciones con Stream API**
- ✅ **Casos edge (mapas vacíos, sin solución)**
- ✅ **Estadísticas y análisis**

## 🔧 Funcionalidades Avanzadas

### Generación de Mapas
- **Mapa predefinido** para pruebas
- **Mapa aleatorio** con porcentaje de obstáculos configurable
- **Laberinto** con patrón específico

### Análisis de Rutas
- **Todas las rutas posibles** entre dos puntos
- **Ruta más corta** (garantizada por BFS)
- **Ruta más larga** (entre todas las encontradas)
- **Estadísticas detalladas** de rutas

### Operaciones Funcionales
- **Filtrado** de celdas por tipo
- **Mapeo** de coordenadas y tipos
- **Reducción** para conteos y estadísticas
- **Agrupación** por características
- **Ordenamiento** por distancia o tipo

## 📚 Conceptos Demostrados

### Stream API de Java
- **Operaciones intermedias**: `filter()`, `map()`, `sorted()`
- **Operaciones terminales**: `collect()`, `reduce()`, `forEach()`
- **Collectors**: `groupingBy()`, `counting()`, `toList()`
- **FlatMap**: Para aplanar estructuras anidadas

### Programación Funcional
- **Expresiones lambda** para operaciones
- **Referencias de métodos** para mayor legibilidad
- **Pipelines** de operaciones
- **Inmutabilidad** en operaciones

### Algoritmos de Grafos
- **DFS** con Stack
- **BFS** con Queue
- **Reconstrucción de rutas**
- **Detección de ciclos**

## 👨‍💻 Autor

Estudiante - Implementación de búsqueda de rutas con Stream API

## 📄 Versión

1.0.0

---

**Nota**: Este proyecto forma parte de la Actividad 3: Manipulación Avanzada con Librerías, enfocada en demostrar el uso de Stream API de Java para manipulación de estructuras de datos complejas.