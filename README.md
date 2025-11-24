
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

# 📘 Ejemplos de Complejidad en Java

---

## 📌 3.1 Complejidad **O(1)** – Constante

El tiempo de ejecución **no depende** del tamaño de los datos.

### **Código Implementado**

```java
public class ComplejidadConstante {
    private int[] a = {10, 20, 30, 40, 50};

    public int obtenerElemento() {

        return a[2]; 
    }
}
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

Esta complejidad ocurre cuando el tiempo de ejecución es independiente de la cantidad de datos.

#### Código Implementado

public class ComplejidadConstante {
    private int[] a = {10, 20, 30, 40, 50};

    public int obtenerElemento() {
        // Acceso directo a memoria mediante índice
        return a[2]; 
    }
}


#### Explicación

Este algoritmo es $O(1)$ porque realiza una única operación básica: acceder a la posición 2 del arreglo. No importa si el arreglo tiene 5 elementos o 10 millones, la computadora tarda exactamente lo mismo en ir a esa dirección de memoria. No existen bucles que recorran la estructura.

---

## ** 2.2 Complejidad O(n) – Lineal **

El tiempo de ejecución crece en proporción directa al tamaño de la entrada ($n$).

#### Código Implementado

public class ComplejidadLineal {
     public void imprimirElementos() {
        int[] a = {10, 20, 30, 40, 50};

        // Un solo ciclo que recorre todos los elementos
        for (int i = 0; i < a.length; i++) {
            System.out.println("Elemento: " + a[i]);
        }
    }
}


#### Explicación

Este método es $O(n)$ debido a la presencia de un ciclo for simple que itera desde $0$ hasta $n$ (el tamaño del arreglo). Si la lista de datos se duplica, el tiempo de ejecución también se duplicará, mostrando un crecimiento lineal.

---

## ** 2.3 Complejidad O(n²) – Cuadrática **

El tiempo de ejecución es proporcional al cuadrado de la entrada. Típico de algoritmos de fuerza bruta.

#### Código Implementado

public class ComplejidadCuadratica {
    public void imprimirPares() {
        int[] a = {1, 2, 3, 4, 5};

        // Dos ciclos anidados
        for (int i = 0; i < a.length; i++) {       // Ciclo externo
            for (int j = 0; j < a.length; j++) {   // Ciclo interno
                System.out.println("Par: (" + a[i] + ", " + a[j] + ")");
            }
        }
    }
}


#### Explicación

La complejidad es $O(n^2)$ porque existen dos bucles anidados. Por cada iteración del bucle externo, el interno se ejecuta completamente $n$ veces.

Total de operaciones = $n \times n$.

Es ineficiente para grandes volúmenes de datos.

---

## ** 2.4 Complejidad O(log n) – Logarítmica **

El tiempo crece muy lentamente. Es característica de algoritmos que dividen el problema a la mitad en cada paso.

#### Código Implementado (Búsqueda Binaria)

public class ComplejidadLogaritmica {
    public int buscar(int[] a, int x) {
        int i = 0, j = a.length - 1;
        while (i <= j) {
            int m = (i + j) / 2; // Divide el rango a la mitad
            if (a[m] == x) return m;
            if (a[m] < x) i = m + 1; // Descarta la mitad izquierda
            else j = m - 1;          // Descarta la mitad derecha
        }
        return -1;
    }
}


#### Explicación

Este algoritmo es $O(\log n)$. En cada vuelta del ciclo while, el rango de búsqueda se reduce a la mitad (/ 2). Esto permite encontrar un dato entre millones de registros con muy pocas comparaciones. Requiere que los datos estén previamente ordenados.

---

## ** 2.5 Complejidad O(n log n) – Linealítmica **

Es más eficiente que la cuadrática y es el estándar para algoritmos de ordenamiento rápidos.

#### Código Implementado

import java.util.Arrays;

public class ComplejidadNLogN {
     public void ordenar() {
        int[] a = {50, 20, 40, 10, 30};
        
        // Arrays.sort usa Dual-Pivot Quicksort
        Arrays.sort(a); 
        
        for (int x : a) {
            System.out.println(x);
        }
    }
}


#### Explicación

El método Arrays.sort() de Java utiliza internamente algoritmos optimizados (como Quicksort o Timsort) que tienen una complejidad promedio de $O(n \log n)$. Realiza particiones logarítmicas ($\log n$) y recorre los elementos ($n$) para ordenarlos.

---

# **Conclusiones**

Jerarquía de Eficiencia: Se concluye que la eficiencia de los algoritmos sigue el orden $O(1) < O(\log n) < O(n) < O(n \log n) < O(n^2)$. Para grandes volúmenes de datos, evitar $O(n^2)$ es crítico para el rendimiento del software.

Impacto de los Bucles: Se demostró mediante código que la principal causa de la degradación del rendimiento es el anidamiento de bucles. Un simple bucle anidado transforma un proceso lineal en uno cuadrático.

Importancia de la Estructura de Datos: La implementación de la búsqueda binaria ($O(\log n)$) evidenció que tener los datos organizados (ordenados) permite utilizar algoritmos mucho más potentes que la simple fuerza bruta.

**POR ESTUDIANTE**: *Jamileth Estefania Kumpanam Segarra, Juan Sebastian Lopez Condo
---
