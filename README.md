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

Esto permite recorrer, validar, asignar y mostrar fácilmente la información introducida por el usuario.    [\[campusunie...epoint.com\]](https://campusunie-my.sharepoint.com/personal/agimenovaillo_student_universidadunie_com/Documents/Archivos%20de%20chat%20de%20Microsoft%C2%A0Copilot/Main.java)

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
