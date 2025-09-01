# 📌 Proyecto Gestor de Inventario CLI en Kotlin

---

### Autor: Emmanuel Galeano Martínez
### Ficha: 3144587 ADSO


## 📖 Descripción

- Este proyecto implementa un sistema de gestión de empleados en la consola utilizando Kotlin.
Permite registrar, consultar, agrupar y calcular información de empleados a partir de colecciones inmutables (List, Map) y operaciones de orden superior (filter, groupBy, map, associate, forEach).

- El programa está diseñado como una aplicación CLI simple que se ejecuta y muestra los resultados directamente en consola.
---
## 🛠️ Funcionalidades principales

- Registrar empleados en una lista

- Cada empleado tiene: nombre, edad, salario, departamento.

- Listar empleados

- Se muestra la lista completa de empleados con sus atributos.

- Filtrar empleados mayores de 30 años

- Uso de la función filter.

- Agrupar empleados por departamento

- Uso de la función groupBy.

- Calcular el salario promedio por departamento

- Uso de map y average.

- Convertir lista en un mapa nombre → salario

- Uso de la función associate.
---
## 🧩 Diseño del código
### 📂 Paquetes principales

- Main.kt → Punto de entrada del programa, ejecuta todas las pruebas del taller.

- Empleado.kt → Contiene la data class Empleado(nombre, edad, salario, departamento).

### 🔹 Conceptos aplicados

- List → Para almacenar la lista inicial de empleados.

- Filter → Para filtrar empleados según su edad.

- GroupBy → Para clasificar empleados por departamento.

- Map + Average → Para calcular promedios de salario.

- Associate → Para crear un mapa nombre → salario.

- ForEach → Para recorrer y mostrar información en consola.
---
## ▶️ Ejecución

- Abrir el proyecto en IntelliJ IDEA.

- Ejecutar Main.kt.

- Se mostrarán los resultados de cada operación en consola:

### Ejemplo de salida:

#### 📋 Lista completa de empleados:
- Empleado(nombre=Lina, edad=25, salario=5300.0, departamento=Ventas)
- Empleado(nombre=Pepe, edad=40, salario=2780.0, departamento=TI)
- Empleado(nombre=Cristian, edad=25, salario=4150.0, departamento=Ventas)
- Empleado(nombre=Nicole, edad=22, salario=3400.0, departamento=Marketing)
- Empleado(nombre=Sergio, edad=35, salario=3250.0, departamento=TI)

#### 🔎 3. Filtrar mayores de 30 años:
- Empleado(nombre=Pepe, edad=40, salario=2780.0, departamento=TI)
- Empleado(nombre=Sergio, edad=35, salario=3250.0, departamento=TI)

#### 📂 4. Agrupar por departamento:
#### Departamento: Ventas
- Lina, 25 años   
- Cristian, 25 años
#### Departamento: TI
- Pepe, 40 años 
- Sergio, 35 años 
#### Departamento: Marketing
- Nicole, 22 años

#### 💰 5. Salario promedio por departamento:
- Departamento: Ventas → Promedio: 4725.0
- Departamento: TI → Promedio: 3015.0
- Departamento: Marketing → Promedio: 3400.0

#### 🗺️ 6. Convertir lista en mapa nombre → salario:
- {Lina=5300.0, Pepe=2780.0, Cristian=4150.0, Nicole=3400.0, Sergio=3250.0}
---
## ✅ Justificación de diseño

- Se usaron colecciones inmutables (List, Map) porque no se requería modificar los datos.

- Todas las operaciones están basadas en funciones de orden superior, siguiendo la guía de colecciones de Kotlin.

- Se aplicaron los 6 puntos del taller de forma clara y separada para que el código sea fácil de leer.