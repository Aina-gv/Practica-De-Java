package Problema1;
import java.util.Scanner;//para leer entradas por teclado
import java.util.ArrayList;//libreria para importar las listas
public class Main {//debe abarcarlo todo

	public static void main(String[] args) {
		ArrayList<vehiculo> lista_vehiculos = new ArrayList<vehiculo>(); //creación de una lista que luego tendra los vehiculos
		ArrayList<conductor> lista_conductores = new ArrayList<conductor>(); 
		Scanner teclado= new Scanner(System.in); //objeto que lee los inputs de teclado 
		int respuesta =0;//para almacenar la respuesta por teclado 
				while(respuesta!=6) {//para que en el 6 se salga
		System.out.println("Bienvenido al programa de alquiler de vehículos");
		System.out.println("Escriba el número de la opción que desee realizar:");
		System.out.println("1- Crear vehículo");
		System.out.println("2- Crear conductor");
		System.out.println("3- Asignar conductor a vehículo");
		System.out.println("4- Finalizar alquiler");
		System.out.println("5- Ver estado de vehículos");
		System.out.println("6- Salir");
		respuesta = Integer.parseInt(teclado.nextLine()); //cambio de la entrada del teclado de strng a int
		// declaramos las variables matricula y nombre porque se usan en distintos casos del switch
		String matricula;
		String nombre;
		boolean existe; //variable para comprobar en los casos 1 y 2 si existe
		conductor conductor_encontrado = null;// se usa en dos casos de un if y se aplica lo mismo
		switch(respuesta){ //if anidados
		case 1:/* pedimos al usuario la matricula por pantalla, comprobamos si existe, si existe se lo
		    * notificamos al usuario y si no 
		    * creamos un objeto vehículo que tenga 
			* matricula y la añadimos a la lista de vehículos
			*/ 
			existe= false;/*esta variable se va a usar al momento de recorrer la lista 
			* para ver si en algun punto coincide lo introducido por el usuario con
			* lo que ya existe, en tal caso cambia a true, 
			* se reestablece a false esa variable al principio de cada caso
			* para poder realizar la comprobación de nuevo
			*/
			System.out.println("Introduce la matricula del vehículo");
			matricula = teclado.nextLine();// para que lo que se lea por teclado se asigne a la variable matricula
				for (int i=0 ; i < lista_vehiculos.size(); i++) { /* el for se recorre la lista de vehículos paso paso y
				* en cada paso (if ->) comprueba si la matricula introducida ya existe comparandola con las
				*  que ya se encuentran en la lista
				*/
					if(lista_vehiculos.get(i).matricula.equals(matricula)) {
						existe = true;/*tras comprobar que hay una coincidencia en lo introducido
						* por el usuario y lo ya existente en la lista
						* cambiamos el valor de existe a true para luego hacer acciones en base a su estado (true/false) */
					}
				
			} 
				if(existe) {System.out.println("La matricula del vehículo ya existe");
				
				}
				else{lista_vehiculos.add(new vehiculo(matricula));//crea el vehiculo en caso de que no exista 
				System.out.println("La matricula del vehículo ya se ha añadido");} 
			break;
			
		case 2:/* pedimos al usuario el nombre del conductor, comprobamos si existe, si existe
		* se lo notificamos al usuario y si no
		*creamos un objeto condcutor que tenga ese nombre
		* y lo añadimos a la lista de conductores 
		*/
			existe = false;
			System.out.println("Introduce el nombre del conductor");
			nombre = teclado.nextLine();//para que pueda escribir 
			for (int i=0 ; i < lista_conductores.size(); i++) { /* el for se recorre la lista de conductores paso paso y
				* en cada paso (if ->) comprueba si el nombre introducido ya existe comparandola con los
				*  que ya se encuentran en la lista
				*/
				if(lista_conductores.get(i).nombre.equals(nombre)) {
					existe=true; // comprueba si el nombre existe
					
				}
				
			}
			
			if(existe) {	
				System.out.println("El nombre del conductor ya existe");// comprueba si el nombre existe
		}
			else{lista_conductores.add(new conductor(nombre));//crea el conductor en caso de que no exista
			System.out.println("El nombre del conductor ya se ha añadido");
		}
				break;
				
		case 3:/* pedimos al usuario el nombre y la matricula, en el primer for comprobamos 
		*que el conductor existe comparando si su nombre figura en la lista de conductores al recorrerla,
		*si existe guarda el objeto conductor con ese nombre en una variable, 
		*si no existe se notifica al usuario
		*luego comprobamos que la matricula existe en la lista de vehículos
		*comparandola de la misma forma que con los conductores
		*y si existe se asigna al objeto cuya matricula coincide el 
		* conductor que hemos guardado previamente y si no existe se notifica al usuario
		*/
			System.out.println("Introduce el nombre del conductor");//no hace falta comprobar pq se ha comprobado en el caso 1 y 2
			nombre = teclado.nextLine();
			System.out.println("Introduce la matricula del vehículo");
			matricula = teclado.nextLine();
			for (int i=0 ; i < lista_conductores.size(); i++) { // variable en plan contador, determina hasta cuando se va a ejecutar, su forma de incremento el contador
				if(lista_conductores.get(i).nombre.equals(nombre)) {
					conductor_encontrado= lista_conductores.get(i);/*
					* En ese for recorremos el Arraylist y comprobamos si
					*el nombre introducido por el usuario coincide con los 
					*que hay en la lista (mediante el if) si coincide,
					* tomamos el objeto conductor de la lista y lo asignamos a una variable(conductor_encontrado).
					* Para  luego en el segundo for poder asignar el objeto conductor al vehículo
					* cuya matricula coincide con la introducida por el usuario
				*/
				}
				else {
					System.out.println("El conductor introducido no existe");
				}
				
			}
			for (int j=0 ; j < lista_vehiculos.size(); j++) { // variable en plan contador, determina hasta cuando se va a ejecutar, su forma de incremento el contador
				if(lista_vehiculos.get(j).matricula.equals(matricula)) {//comprueba si la matricula introducida es igual a la de la lista 
					lista_vehiculos.get(j).conductor=conductor_encontrado;// copia los datos del conductor que ha encontrado antes al introducir el nombre y los asigna al vehiculo de la lista que ha encontrado
					lista_vehiculos.get(j).estado= "ocupado";//cambia su estado puesto que ya no esta libre
					System.out.println("Se ha asignado correctamente el conductor al vehículo");
				}
				else {
					System.out.println("La matricula introducida no existe");
				}
			}

			    break;
		case 4:/*pedimos la matricula al usuario y recorremos la lista de vehículos para ver si existe
		*si existe retira el conductor asigando y cambia su estado disponible 
		*y si no existe se notifica al usuario 
		*/
			System.out.println("Introduce la matricula del vehículo");
			matricula = teclado.nextLine();
			for (int i=0 ; i < lista_vehiculos.size(); i++) { // variable en plan contador, determina hasta cuando se va a ejecutar, su forma de incremento el contador
				if(lista_vehiculos.get(i).matricula.equals(matricula)) {
					lista_vehiculos.get(i).conductor=null;
					lista_vehiculos.get(i).estado= "disponible";
					System.out.println("Se ha finalizado el alquiler del vehículo ;)");
				}
				else {
					System.out.println("La matricula introducida no existe");
				}
			}
			break;
		case 5:/*se pide la matricula por pantalla al usuario y se recorre la lista
		* de vehículos para comprobar si existe, si existe se imprime por pantalla su estado
		* y si su estado es ocupado adicionalmente imprimirá por pantalla su conductor
		* si no existe se notifica al usuario 
		*/ 
			System.out.println("Introduce la matricula del vehículo");
			matricula = teclado.nextLine();
			for (int i=0 ; i < lista_vehiculos.size(); i++) { // variable en plan contador, determina hasta cuando se va a ejecutar, su forma de incremento el contador
				if(lista_vehiculos.get(i).matricula.equals(matricula)) {
					System.out.println("Estado del vehículo:" + lista_vehiculos.get(i).estado );
					if(lista_vehiculos.get(i).estado.equals("ocupado")){
						System.out.println("Conductor:" + lista_vehiculos.get(i).conductor.nombre + " ;)");//aqui encuentra el nombre del conductor
						
					}
				}
				else {
					System.out.println("La matricula introducida no existe");
				}
			}
			break;
		}
		

	}
	}

}

