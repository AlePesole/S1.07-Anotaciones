# S1.07-Anotaciones
**Descripción**: En este módulo trabajaremos con anotaciones, una funcionalidad que permite añadir metadatos a nuestro código fuente para influir en su comportamiento o enriquecerlo con información adicional. 

## 📌 Nivel 1 - Anotaciones básicas

## Ejercicio 1 - Override
-Crea una jerarquía de objetos con tres clases: `Worker`, `WorkerOnline` y `WorkerOnsite`.

-La clase `Worker` tiene los atributos `name`, `surname`, `hourlyRate`, y el método `calculateSalary()`que recibe por parámetro el número de horas trabajadas y lo multiplica por el `hourlyRate`. Las clases hijas deben sobreescribirlo, empleando `@Override`.

-Desde el`main()` de la clase Principal, realiza las invocaciones necesarias para demostrar el funcionamiento de la anotación `@Override`.

## Ejercicio 2 - Deprecated
-Añade a las clases hijas algunos métodos obsoletos `@Deprecated`, y utiliza la anotación correspondiente. Invoca desde una clase externa los métodos obsoletos, suprimiendo mediante la correspondiente anotación los “warnings” para ser obsoletos.

## 📌 Nivel 2 - Creación de anotaciones personalizadas

## Ejercicio 1 - JSON Serialization
-Crea una anotación personalizada que debe permitir serializar un objeto Java en un archivo JSON. La anotación debe recibir el directorio donde se colocará el archivo resultante.


## 🛠 Tecnologías
- Java 21
- IntelliJ IDEA
- GitHub

## 🚀 Clonar repositorio
`git clone https://github.com/AlePesole/S1.07-Anotaciones.git`