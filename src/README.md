Proyecto: Ejemplo de Patrón de Diseño Fábrica con Comida Chilena

Este proyecto es una aplicación de consola escrita en Java que demuestra el patrón de diseño Fábrica (Factory Pattern) utilizando platos típicos de Chile como ejemplo. El objetivo es mostrar cómo centralizar la creación de objetos sin exponer la lógica de instanciación al código cliente.

Descripción del Patrón

El patrón de diseño Fábrica permite crear objetos sin especificar la clase exacta, delegando la creación a una clase Factory. Esto mejora la extensibilidad, evita lógica duplicada y facilita agregar nuevas variantes sin modificar el código cliente.

En este ejemplo, el cliente solicita un plato chileno por su nombre (charquicán, cazuela o empanada), y la fábrica devuelve el objeto correspondiente.

Tecnologías utilizadas

Java 17

Maven como gestor de dependencias

Patrón de diseño Factory Pattern

Aplicación de consola

Estructura del proyecto

src/main/java
├─ com.example.factory
│ ├─ Main.java
│ ├─ factory
│ │ └─ ComidaFactory.java
│ ├─ model
│ │ ├─ Comida.java
│ │ ├─ Charquican.java
│ │ ├─ Cazuela.java
│ │ └─ Empanada.java

pom.xml

Ejecución

Clonar el repositorio o copiar el proyecto.

Abrir una terminal en el directorio del proyecto.

Ejecutar:

mvn clean package
java -jar target/factory-comida-chilena-1.0.jar

El programa imprimirá por consola los platos solicitados con sus descripciones.

Ejemplo de salida

Comida solicitada: charquican
Plato: Charquicán
Descripción: Guiso típico chileno con carne, papas, zapallo y verduras.

Comida solicitada: empanada
Plato: Empanada de Pino
Descripción: Masa rellena con pino de carne, huevo y aceituna.

Cómo extender el proyecto

Crear una nueva clase que extienda Comida (por ejemplo, PastelDeChoclo).

Implementar los métodos getNombre() y getDescripcion().

En ComidaFactory, agregar una nueva condición para devolver la nueva comida.

El código cliente seguirá igual sin modificarse.

Objetivo educativo

Este proyecto está diseñado para practicar:

Uso del patrón Factory Pattern en Java

Separación de responsabilidades

Uso de Maven

Organización de código orientado a objetos