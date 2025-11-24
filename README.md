
# **INFORME DE INVESTIGACION**


![alt text](image.png)


### **Asignatura:** Estructura de Datos

### **Tema:** Proyecto de Complejidad y Eficiencia de Algoritmos


# Integrantes:
- Jamileth Estefania Kumpanam Segarra - [Enlace a GitHub](https://github.com/jamileth-kumpanam)
- Juan Sebastian Lopez Condo - [Enlace a GitHub](https://github.com/Sebasl2006)

# Objetivos:

### Objetivo General 

Analizar la eficiencia y el rendimiento de los algoritmos mediante el estudio de la Teoría de la Complejidad Computacional y su aplicación práctica en lenguaje Java, para comprender cómo el diseño del código impacta en el consumo de recursos (tiempo y espacio).

### Objetivos Específicos

#### Fundamentar Teóricamente:
los conceptos de complejidad algorítmica, diferenciando entre coste temporal y espacial, así como los factores que influyen en el tiempo de ejecución.

#### Comprender y aplicar las notaciones asintóticas:
para clasificar algoritmos según su comportamiento en el mejor, peor y caso promedio.

#### Implementar en Java:
ejemplos prácticos de código que representen las distintas clases de complejidad (constante, lineal, cuadrática, logarítmica, etc.).

#### Evaluar críticamente:
cada fragmento de código implementado, justificando por qué pertenece a una complejidad específica mediante el análisis de sus instrucciones y ciclos.


# Marco Teórico: 


## **1. Teoría de la Complejidad**

*La teoría de la complejidad computacional es una rama fundamental de las ciencias de la computación que se centra en clasificar los problemas computacionales de acuerdo con su dificultad inherente y en relacionar estas clases entre sí.

### 1.1 Definición general

La complejidad algorítmica se define como la métrica que evalúa la cantidad de recursos computacionales que requiere un algoritmo para resolver un problema determinado. Estos recursos se analizan en función del tamaño de la entrada de datos, denotado usualmente como $n$. El objetivo no es medir el tiempo exacto en segundos, sino describir cómo crece el consumo de recursos a medida que $n$ aumenta (crecimiento asintótico).

### 1.2 Importancia en la resolución de problemas

En el desarrollo de software, resolver un problema no solo implica encontrar una solución correcta, sino encontrar una solución eficiente. La importancia de este análisis radica en la escalabilidad:

Un algoritmo ineficiente puede funcionar bien con pocos datos (ej. 10 elementos), pero volverse inútil con grandes volúmenes de información (ej. 1 millón de elementos).

Permite predecir el comportamiento del software antes de implementarlo en entornos de producción.

Ayuda a elegir la estructura de datos adecuada para optimizar el rendimiento.

### 1.3 Eficiencia de algoritmos

La eficiencia se mide principalmente a través de dos dimensiones:

* Coste temporal: Se refiere al tiempo de ejecución del algoritmo. No se mide en unidades de tiempo estándar (segundos), sino en el número de operaciones elementales (asignaciones, comparaciones, operaciones aritméticas) que realiza el procesador en función de la entrada n
* Coste espacial: Se refiere a la cantidad de memoria (RAM) que necesita el algoritmo para ejecutarse. Esto incluye el espacio para las variables, las estructuras de datos y la pila de llamadas (en caso de recursividad).

### 1.4 Factores de tiempo de ejecución

El tiempo que tarda un programa en ejecutarse depende de diversos factores, que se dividen en dos categorías:

* Factores propios: Dependen directamente del diseño del algoritmo. Incluyen la eficiencia del código, la complejidad de las estructuras de datos utilizadas y la lógica empleada. 
* Factores circunstanciales (Externos): Son ajenos al algoritmo. Incluyen la potencia del hardware (CPU, RAM), el lenguaje de programación, el compilador, el sistema operativo y la carga actual del sistema.
* Análisis teórico (A priori): Es una evaluación matemática de la complejidad (usando notación asintótica) independiente del hardware. Es universal y constante.
* Análisis experimental (A posteriori): Consiste en ejecutar el algoritmo ("benchmarking") y medir el tiempo real. Este análisis varía según la máquina donde se ejecute.

### 1.5 Notación de complejidad

Para estandarizar el análisis teórico, se utilizan notaciones matemáticas que describen el comportamiento límite de una función.

![alt text](image-1.png)

* Big O: Representa la cota superior o el peor escenario posible. Nos garantiza que el algoritmo no tardará más de este tiempo. Es la notación más utilizada en la industria porque ofrece una garantía de rendimiento.
* Mejor caso: Es el escenario donde el algoritmo realiza la menor cantidad de operaciones posibles (ej. encontrar un elemento en la primera posición de un arreglo).
* Peor caso: Es el escenario donde el algoritmo realiza el máximo número de operaciones (ej. el elemento buscado no existe o está al final).
* Caso promedio: Es el comportamiento esperado del algoritmo con una entrada de datos aleatoria típica.
* Big O, Ω, Θ: 

Big O ($O$): Describe el límite superior (Upper bound). "El algoritmo no será más lento que esto".

Omega ($\Omega$): Describe el límite inferior (Lower bound). "El algoritmo no será más rápido que esto" (Mejor caso).

Theta ($\Theta$): Describe el límite exacto (Tight bound). Se usa cuando el límite superior e inferior coinciden asintóticamente.

---

## **2. Ejemplos de Complejidad en Java**

En esta sección se presentan las clases creadas dentro del proyecto y el análisis correspondiente a cada una.

---

## **2.1 Complejidad O(1) – Constante**

### **Archivo:** `ComplejidadConstante.java`

### **Código del ejemplo**

```java
public void ejemplo() {
    System.out.println("Ejemplo O(1)");
    int x = 10;
    int y = 5;
    int suma = x + y;
}
```

### **Explicación resumida**

*(Aquí el estudiante explica por qué es O(1))*

---
**PARA CADA COMPLEJIDAD, REPETIR LA ESTRUCTURA ANTERIOR**


# **Conclusiones**

*(Aquí el estudiante agrega conclusiones propias del trabajo)*

**POR ESTUDIANTE**: *(Nombre completo del estudiante)*

---

