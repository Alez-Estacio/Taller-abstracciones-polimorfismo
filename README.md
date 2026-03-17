# Taller de diseño y programación: Abstracciones, interfaces y polimorfismo

Proyecto académico desarrollado en **Java** para aplicar los conceptos de **clases abstractas, interfaces, herencia, polimorfismo, sobrecarga y sobreescritura de métodos**, tomando como contexto la clasificación de las naves espaciales.

## Descripción

Este proyecto modela diferentes tipos de naves espaciales mediante programación orientada a objetos.  
A partir de una estructura base común, se implementan comportamientos específicos para cada tipo de nave, permitiendo demostrar de manera práctica el uso de abstracciones e interfaces dentro de Java.

El programa se ejecuta mediante consola y presenta un menú interactivo que permite crear distintos tipos de naves espaciales. La ejecución se mantiene activa hasta que el usuario decide finalizarla.

## Objetivo

Desarrollar una solución en Java que permita representar distintos tipos de naves espaciales aplicando:

- Clase abstracta
- Interfaces
- Herencia
- Polimorfismo
- Sobrecarga de métodos
- Sobreescritura de métodos
- Uso de estructuras de control como `switch-case` y ciclos repetitivos

## Conceptos aplicados

### Clase abstracta
Se creó la clase abstracta `NaveEspacial`, que contiene los atributos generales y los comportamientos comunes de todas las naves.

### Interfaces
Se implementaron interfaces para representar comportamientos especializados:

- `Propulsable`
- `Explorable`
- `Habitable`
- `Acoplable`

### Polimorfismo
Las naves se manipulan mediante referencias del tipo `NaveEspacial`, permitiendo que cada objeto responda de forma distinta según su implementación concreta.

### Sobreescritura
Cada clase hija redefine los métodos abstractos heredados de la clase base, como:

- `despegar()`
- `ejecutarMision()`

### Sobrecarga
Se implementó la sobrecarga del método:

- `comunicar()`
- `comunicar(String mensaje)`

## Estructura del proyecto

```text
src/main/java/org/example
│
├── Acoplable.java
├── CapsulaTripulada.java
├── EstacionEspacial.java
├── Explorable.java
├── Habitable.java
├── Lanzadera.java
├── NaveEspacial.java
├── PrincipalNaves.java
├── Propulsable.java
└── SondaRobotica.java