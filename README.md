# **Sistema de Alquiler de Vehículos – Proyecto Java**

Este proyecto implementa un sistema básico de alquiler de vehículos por consola utilizando Java. Permite crear vehículos, crear conductores, asignar un conductor a un vehículo, finalizar un alquiler y consultar estados. Todo se realiza mediante menús interactivos.

***

# **¿Para qué sirve este proyecto?**

El proyecto sirve para simular de manera sencilla cómo funciona un sistema de alquiler de vehículos:

*   Crear vehículos con matrícula única
*   Registrar conductores
*   Asignar un conductor a un vehículo libre
*   Marcar un vehículo como ocupado/disponible
*   Finalizar un alquiler
*   Consultar el estado de cualquier vehículo

En resumen, reproduce el ciclo básico de un sistema de alquiler real.

***

# **¿Qué problema estoy resolviendo con esto?**

El proyecto resuelve la necesidad de:

*   Gestionar correctamente listas de objetos
*   Evitar duplicados (mismo nombre o matrícula)
*   Asignar objetos entre sí (vehículo ↔ conductor)
*   Mantener estados (“disponible” / “ocupado”)
*   Identificar errores de usuario en la entrada
*   Crear un menú interactivo claro y funcional

En un nivel más académico, también sirve para:

*   Practicar clases y objetos
*   Usar ArrayList
*   Trabajar con condicionales y bucles
*   Manejar entradas por consola
*   Aplicar composición (un vehículo tiene un conductor)

***

# **Estructura del proyecto**

El proyecto se compone de tres clases principales:

### 1️ **conductor.java**

Contiene el nombre del conductor. Muy simple: solo un atributo y un constructor.   

### 2️ **vehiculo.java**

Representa un vehículo con:

*   matrícula
*   estado (“disponible” o “ocupado”)
*   conductor asignado (puede ser null)    

### 3️ **Main.java**

Lógica principal del programa: menú, listas, asignaciones, condiciones.   
***

# **¿Qué puede hacer el usuario?**

Desde el menú principal se puede:

1.  Crear vehículo
2.  Crear conductor
3.  Asignar conductor a vehículo
4.  Finalizar alquiler
5.  Ver estado de vehículos
6.  Salir

Cada opción activa un bloque de código que gestiona la lógica interna del sistema.

***

# **Cómo trabajé el código y por qué así**

### Separé la lógica en clases pequeñas

Vehículo y conductor son clases simples para que Main pueda centrarse en la lógica del programa.

### Usé dos ArrayList independientes

*   `lista_vehiculos`
*   `lista_conductores`

Esto permite recorrer, validar, asignar y mostrar fácilmente la información introducida por el usuario.   

### Validación manual para evitar duplicados

Por ejemplo, antes de crear un vehículo, recorro la lista para ver si la matrícula ya existe:

```java
for (int i=0 ; i < lista_vehiculos.size(); i++) {
    if(lista_vehiculos.get(i).matricula.equals(matricula)) {
        existe = true;
    }
}
```

 

Esto evita errores que podrían romper el sistema o generar inconsistencias.

###  Asigné objetos completos, no solo strings

Cuando asigno conductor a vehículo, asigno el **objeto conductor**, no solo el nombre:

```java
lista_vehiculos.get(j).conductor = conductor_encontrado;
lista_vehiculos.get(j).estado = "ocupado";
```


Esto permite acceder luego al nombre del conductor desde el vehículo.

***

# **Flujo del sistema**

Un ejemplo del flujo general del programa:

1.  El usuario crea un vehículo.
2.  El usuario crea un conductor.
3.  Selecciona “asignar conductor”.
4.  El vehículo pasa a estado “ocupado”.
5.  Al final del alquiler, se elimina el conductor y el vehículo queda “disponible”.

***

# **Dificultades que tuve (y cómo las resolví)**

### 1. Validar existencia de matrícula y nombre

Tuve que asegurarme de no duplicar elementos en las listas.

### 2. Trabajar con null para los conductores

Al principio, un vehículo no tiene conductor.  
Tuve que controlar cuándo asignarlo y cuándo limpiarlo.

### 3. Lógica con bucles anidados

Asignar conductor requería:

*   buscar conductor
*   buscar vehículo
*   asignar uno a otro

Esto implicó controlar muchas condiciones y posibles errores del usuario.

### 4. Mostrar mensajes correctos en cada caso

Escribir correctamente los mensajes cuando algo **no existe** fue clave para que el usuario entendiera qué estaba pasando.

***

# **¿Por qué estructuré el código así?**

*   Porque es un proyecto donde separar clases simplifica mucho todo.
*   Main solo debería coordinar acciones, no representar datos.
*   Los objetos permiten relacionar conductor y vehículo de forma natural.
*   ArrayList facilita recorrer, buscar y validar entradas.

En conjunto, esto hace que el programa sea más **ordenado, entendible y escalable**.

***

# **Ejemplo de código real del menú**

```java
System.out.println("1- Crear vehículo");
System.out.println("2- Crear conductor");
System.out.println("3- Asignar conductor a vehículo");
System.out.println("4- Finalizar alquiler");
System.out.println("5- Ver estado de vehículos");
System.out.println("6- Salir");
respuesta = Integer.parseInt(teclado.nextLine());
```

Esto hace que el flujo sea claro para cualquier usuario.

***

# **Conclusión**

Este proyecto me ayudó a practicar:

*   POO en Java
*   Arrays dinámicos
*   Validación de datos
*   Relaciones entre objetos
*   Menús interactivos
*   Manejo de estados

Es un buen ejemplo de cómo organizar un programa realista sin demasiada complejidad pero con mucho aprendizaje detrás.

# 📇 **Gestor de Contactos – Proyecto Java (Consola)**

Este proyecto implementa un **gestor de contactos por consola**, desarrollado en Java, que permite añadir, eliminar, buscar, modificar y listar contactos almacenados en una lista dinámica (`ArrayList`).

Cada contacto contiene:

*   Nombre
*   Teléfono
*   Correo electrónico

El programa está estructurado mediante un menú interactivo para hacer su uso muy claro e intuitivo.

***

# **¿Para qué sirve este proyecto?**

Este proyecto sirve como una herramienta sencilla pero funcional para:

*   Gestionar contactos personales o profesionales
*   Practicar el manejo de **ArrayLists**, entrada por teclado y lógica condicional
*   Entender cómo funcionan las estructuras dinámicas en Java
*   Aplicar programación orientada a objetos mediante la clase `contacto`

En definitiva, es un mini-sistema de agenda digital.

***

# **¿Qué problema estoy resolviendo?**

El proyecto resuelve necesidades reales como:

*   Evitar contactos duplicados
*   Almacenar información estructurada
*   Buscar datos de forma rápida
*   Gestionar una lista completa de contactos
*   Modificar datos sin eliminar el contacto

Y además, a nivel académico, te permite practicar:

*   Recorridos de listas
*   Validaciones de entradas
*   Programación modular
*   Menús interactivos
*   Uso de múltiples clases

***

# **Estructura del proyecto**

## 1️ **contacto.java**

Define los atributos esenciales de un contacto:

*   `nombre`
*   `telefono`
*   `correo`

Con un constructor simple que inicializa los valores.  
Ejemplo:

```java
public contacto(String nombre_introducido, String telefono_introducido, String correo_introducido) {
    this.nombre = nombre_introducido;
    this.telefono = telefono_introducido;
    this.correo = correo_introducido;
}
```

***

## 2️ **Main.java** – Lógica del programa

Contiene:

*   El menú principal
*   La lista de contactos
*   Todas las acciones disponibles   

***

# **Funciones principales del menú**

## 1. Añadir contacto

Comprueba si el nombre ya existe para evitar duplicados.

```java
if(lista_contactos.get(i).nombre.equals(nombre)) {
    existe = true;
}
```

Si no existe, solicita teléfono y correo y lo añade a la lista.

***

## 2. Eliminar contacto

Busca el nombre y si existe, lo elimina usando su posición. 

***

## 3. Buscar contacto

Muestra los datos completos del contacto buscado:

```java
System.out.println(lista_contactos.get(posicion).nombre);
System.out.println(lista_contactos.get(posicion).telefono);
System.out.println(lista_contactos.get(posicion).correo);
```


***

## 4. Ver todos los contactos

Recorre la lista y muestra únicamente los nombres. 

***

## 5. Modificar contacto

Permite cambiar el teléfono y correo del contacto seleccionado:

```java
lista_contactos.get(posicion).correo = correo;
lista_contactos.get(posicion).telefono = telefono;
```

***

# **Cómo trabajé este proyecto y por qué así**

### Uso de `ArrayList`

Elegí ArrayList porque permite:

*   Añadir contactos dinámicamente
*   Eliminar elementos sin dificultad
*   Recorrerlos fácilmente
*   Buscar coincidencias

### Separación en dos clases

*   `contacto` → para almacenar los datos (modelo)
*   `Main` → para gestionar la lógica (controlador)

Esto hace el proyecto más organizado y escalable.

### Validación de existencia

Antes de añadir, eliminar o modificar, recorro la lista para evitar errores del usuario.

### Menú interactivo

Uso un `while` que se ejecuta hasta que el usuario elige salir (opción 6).  
Esto evita reinicios del programa y hace la experiencia fluida.

***

# **Dificultades que resolví**

###  1. Evitar nombres duplicados

Hubo que implementar recorridos completos para comprobar coincidencias.

###  2. Controlar índices

Para modificar o eliminar, guardo la posición exacta del contacto.

###  3. Validaciones de entrada

El usuario puede escribir cualquier cosa, así que el código debía controlar errores.

###  4. Actualización de datos

Modificar campo por campo sin romper el objeto original.

***

# **Ejemplo del menú real**

```java
System.out.println("1- Añadir contacto");
System.out.println("2- Eliminar contacto");
System.out.println("3- Buscar contacto");
System.out.println("4- Ver todos los nombres");
System.out.println("5- Modificar contacto");
System.out.println("6- Salir");
```


***

# **Conclusión**

Este proyecto me permitió mejorar en:

*   Manejo de listas dinámicas
*   Programación orientada a objetos
*   Validación y control de errores
*   Recorridos de listas y uso de `.equals()`
*   Interacción por consola
*   Organización del código en múltiples clases

Aunque es un programa sencillo, abarca conceptos muy importantes que se utilizan en proyectos más grandes.

# **Sistema de Gestión de Vehículos de Alquiler – Interfaz Gráfica en Java (Swing)**

Este proyecto implementa un **sistema de gestión de alquileres de vehículos con interfaz gráfica (Swing)**.  
Permite añadir vehículos, calcular el precio del alquiler según tipo y características, y mostrar un resumen de todos los vehículos registrados.

Es uno de tus proyectos más completos porque combina:

*   POO
*   Listas dinámicas
*   Interfaces gráficas (Swing)
*   Validaciones
*   Eventos y ActionListeners
*   Lógica de cálculo independiente

***

# **¿Para qué sirve este proyecto?**

Este proyecto sirve para simular cómo funciona una empresa de alquiler de vehículos:

*   Registrar vehículos con sus características
*   Calcular el precio del alquiler según tipo, peso, plazas y días
*   Mostrar información detallada en pantalla
*   Generar una tabla con los precios de toda la flota

Es un sistema interactivo, visual y útil para entender cómo unir **POO + GUI + lógica**.

***

# **¿Qué problema resuelve?**

Este programa resuelve la necesidad de:

*   Gestionar una lista de vehículos disponibles para alquilar
*   Calcular precios de manera automática desde una interfaz
*   Mostrar datos al usuario de forma clara dentro de una ventana
*   Validar matrículas repetidas
*   Diferenciar tipos de vehículos y aplicar reglas distintas a cada uno

En términos de programación, resuelve:

cómo conectar una GUI con una estructura de datos  
cómo crear interfaces con Swing  
cómo ejecutar métodos de objetos desde eventos  
cómo formatear texto en áreas de información

***

# **Estructura del proyecto**

## 1️ **Clase vehiculoAlquiler**

Representa a cada vehículo con:

*   matrícula
*   número de plazas
*   peso
*   tipo de vehículo (coche, minibus, furgoneta, camión)

Incluye el método:

```java
public float calcularprecio(int dias) { ... }
```


Este método calcula el precio en función del tipo:

*   🚗 coche → usa plazas y días
*   🚌 minibus → depende de plazas
*   🚚 furgoneta → depende del peso
*   🚛 camión → peso + extra

***

## 2️ **Clase Main (Interfaz gráfica)**

Basada totalmente en Swing, contiene:

*   La ventana (`JFrame`)
*   Paneles de botones
*   Panel de información
*   Botones: **Añadir vehículo**, **Obtener precio**, **Mostrar precios**
*   Área de texto para mostrar resultados

Ejemplo del constructor:   

```java
setSize(550,400);
setTitle("Ainara Alquileres");
setLayout(null);
```

Además implementa `ActionListener` para leer los clics del usuario.

***

# **Funciones principales**

## **1. Añadir vehículo**

*   Pide la matrícula
*   Verifica si ya existe
*   Solicita plazas, peso y tipo
*   Crea un objeto `vehiculoAlquiler`
*   Lo añade a la lista

Código destacado:  

```java
lista_vehiculoAlquiler.add(new vehiculoAlquiler(
    matricula_introducida, plazas_introducidas, peso_introducido, vehiculo_introducido));
```

***

## **2. Obtener precio (por matrícula)**

*   Busca el vehículo
*   Pide número de días
*   Calcula el precio llamando al método `calcularprecio()`
*   Muestra los resultados en la interfaz

```java
textoinformacion.setText(
   "Tipo de vehiculo: " + lista_vehiculoAlquiler.get(i).vehiculo +
   "\n Matricula del vehiculo:" + lista_vehiculoAlquiler.get(i).matricula +
   "\n Dias introducidos:" + dias_introducidos +
   "\n Precio del alquiler:" + lista_vehiculoAlquiler.get(i).calcularprecio(dias_introducidos));
```

***

## **3. Mostrar precios de todos los vehículos**

Genera automáticamente una tabla con:

*   Tipo
*   Matrícula
*   Días
*   Precio calculado

```java
acumuladordetexto += lista_vehiculoAlquiler.get(i).vehiculo +
    "\t " + lista_vehiculoAlquiler.get(i).matricula +
    "\t " + dias_introducidos +
    "\t " + lista_vehiculoAlquiler.get(i).calcularprecio(dias_introducidos) + "\n";
```

***

#  **Cómo trabajé este proyecto (y por qué así)**

### Elegí Swing porque necesitaba una interfaz clara

Swing permite añadir botones, textos y paneles con colores personalizados.  
Además, es perfecto para proyectos pequeños de escritorio.

### Separé la lógica en dos clases

*   **vehiculoAlquiler** → datos + cálculos
*   **Main** → interfaz + interacciones

Esto mejora la organización y claridad.

### Usé `ArrayList` para almacenar vehículos

Permite:

*   añadir
*   recorrer
*   buscar
*   generar tablas

### Implementé ActionListener

Para detectar qué botón pulsa el usuario y ejecutar la acción correspondiente.

### Mantuve el diseño minimalista

Dos paneles:

*   uno para botones
*   otro para información

Colores suaves y buena legibilidad.

***

# **Dificultades y cómo las resolví**

### Validación de matrículas duplicadas

Recorro la lista para evitar errores.

### Manejo de GUI con posiciones absolutas

Usar `setLayout(null)` requiere mucho control manual, pero te permitió aprender cómo funcionan las coordenadas en Swing.

### Formateo de información

Crear tablas en texto incluyó saltos de linea y tabuladores.

### Conversión de tipos

Tuve que convertir strings a `int` o `float` usando `Integer.parseInt()`.

***

# **Conclusión**

Este proyecto te permitió practicar:

*   Interfaces gráficas en Java
*   Gestión de listas dinámicas
*   Programación orientada a objetos
*   Validación de datos
*   Eventos y botones
*   Cálculo dinámico según atributos
*   Estructuración limpia del código

Es uno de los proyectos más completos por combinar **POO + Swing + lógica + diseño visual**.

