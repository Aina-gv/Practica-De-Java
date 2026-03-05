package Problema2;

import java.util.ArrayList;//libreria de las listas
import java.util.Scanner;//libreria que lee por teclado

public class Main {

	public static void main(String[] args) {
		ArrayList<contacto> lista_contactos = new ArrayList<contacto>(); 
		Scanner teclado= new Scanner(System.in); //objeto que lee los inputs de teclado 
		int respuesta =0;//para almacenar la respuesta por teclado 
		while(respuesta!=6) {//para que en el 6 se salga
		System.out.println("Bienvenido al programa del gestor de contactos");
		System.out.println("Escriba el número de la opción que desee realizar:");
		System.out.println("1- Añadir contacto");
		System.out.println("2- Eliminar contacto");
		System.out.println("3- Buscar contacto");
		System.out.println("4- Ver todos los nombres");
		System.out.println("5- Modificar contacto");
		System.out.println("6- Salir");
		respuesta = Integer.parseInt(teclado.nextLine()); //cambio de la entrada del teclado de string a int
		boolean existe;
		String nombre, telefono, correo;
		int posicion=0; // para guardar la posicion en la lista del contacto repetido 
		switch(respuesta){ //if anidados
		case 1:/* pedimos al usuario el nombre del contacto, comprobamos si existe, si existe le
		     * indicamos que el contacto con ese nombre ya esta creado y volvemos al menu 
		     * en caso de no existir continuamos pidiendo el resto de datos 
		     * y añadimos el contacto a la lista
			*/
				existe = false;
				System.out.println("Introduce el nombre del contacto");
				nombre= teclado.nextLine();
				for (int i=0 ; i < lista_contactos.size(); i++) { /* el for se recorre la lista de contactos paso paso y
				 * en cada paso (if ->) comprueba si el nombre introducido ya existe comparandola con los
				 *  que ya se encuentran en la lista
				 */
					if(lista_contactos.get(i).nombre.equals(nombre)) {
						existe=true; // comprueba si el nombre existe
						
					}
					
				}
				
				if(existe) {	
					System.out.println("El nombre del contacto ya existe");// comprueba si el nombre existe
					
					break;
				
		}else{
				System.out.println("Introduce el telefono del contacto");
				telefono= teclado.nextLine();
				System.out.println("Introduce el correo del contacto");
				correo= teclado.nextLine();
				lista_contactos.add(new contacto(nombre,telefono,correo));//crea el contacto en caso de que no exista
				System.out.println("El nombre del contacto ya se ha añadido");
			}
					break;
					
		case 2:/* pedimos al usuario el nombre del contacto, comprobamos si existe, si existe 
		     * eliminamos el contacto de la lista y volvemos al menu 
		     * en caso de no se lo indicamos y volvemos al menu
			*/
			existe = false; // para que al comprobar si existe hacemos una cosa u otra
			System.out.println("Introduce el nombre del contacto que quieras eliminar");
			nombre= teclado.nextLine();
			for (int i=0 ; i < lista_contactos.size(); i++) { /* el for se recorre la lista de contactos paso paso y
			 * en cada paso (if ->) comprueba si el nombre introducido ya existe comparandola con los
			 *  que ya se encuentran en la lista
			 */
				if(lista_contactos.get(i).nombre.equals(nombre)) { // comprueba si el nombre que ha introducido el usuario esta en la lista
					posicion= i;//guarda la posicion donde esta en la lista
					existe=true; 
				}
			}
			
			if(existe) { // comprueba si el nombre existe y lo elimina
				System.out.println("El contacto ha sido eliminado");
				lista_contactos.remove(posicion);
				
				break;
			
	}else{
			System.out.println("El contacto no existe");
		}
				break;
				
		case 3:/* pedimos al usuario el nombre del contacto, comprobamos si existe, si existe 
		     * mostramos los datos del contacto y volvemos al menu 
		     * en caso de que no se lo indicamos que no existe el contacto y volvemos al menu
			*/
			existe = false; // para que al comprobar si existe hacemos una cosa u otra
			System.out.println("Introduce el nombre del contacto que quieras buscar");
			nombre= teclado.nextLine();
			for (int i=0 ; i < lista_contactos.size(); i++) { /* el for se recorre la lista de contactos paso paso y
			 * en cada paso (if ->) comprueba si el nombre introducido ya existe comparandola con los
			 *  que ya se encuentran en la lista
			 */
				if(lista_contactos.get(i).nombre.equals(nombre)) {// comprueba si el nombre que ha introducido el usuario esta en la lista
					posicion= i;//guarda la posicion donde esta en la lista
					existe=true; 
				}
			}
			
			if(existe) {// comprueba si el nombre existe y muestra los datos
				System.out.println("Datos del contacto:");
				System.out.println(lista_contactos.get(posicion).nombre);
				System.out.println(lista_contactos.get(posicion).telefono);
				System.out.println(lista_contactos.get(posicion).correo);
				break;
			
	}else{
			System.out.println("El contacto no existe");
		}
				break;
				
		case 4://recorremos la lista de contactos e imprimimos por pantalla el nombre de cada uno

			System.out.println("Todos los contactos:");
			for (int i=0 ; i < lista_contactos.size(); i++) { /* el for se recorre la lista de contactos paso paso y
			 * en cada paso (if ->) comprueba si el nombre introducido ya existe comparandola con los
			 *  que ya se encuentran en la lista
			 */
				System.out.println(lista_contactos.get(i).nombre);/*como la i es la que toma todos los valores
				* de la lista de contactos
				* usamos esa variable para mostrar cada nombre de la lista */

			}
			
	         	break;
	         	
		case 5: /* pedimos al usuario el nombre del contacto, comprobamos si existe, si existe le
		     * pedimos los nuevos datos y modificamos el contacto
		     * en caso de no existir se lo indicamos al usuario */
				existe = false;
				System.out.println("Introduce nombre de contacto a modificar");
				nombre= teclado.nextLine();
				for (int i=0 ; i < lista_contactos.size(); i++) { /* el for se recorre la lista de contactos paso paso y
				 * en cada paso (if ->) comprueba si el nombre introducido ya existe comparandola con los
				 *  que ya se encuentran en la lista
				 */
					if(lista_contactos.get(i).nombre.equals(nombre)) {
						existe=true; // comprueba si el nombre existe
						posicion= i;//guarda la posicion donde esta en la lista
						
					}
					
				}
				
				if(existe) {	
					System.out.println("Introduce el nuevo telefono del contacto");
					telefono= teclado.nextLine();
					System.out.println("Introduce el  nuevo correo del contacto");
					correo= teclado.nextLine();
					lista_contactos.get(posicion).correo=correo;/*al contacto que hemos encontrado y
					* hemos guardado su posicion en la lista
					* le asignamos el nuevo correo y luego el nuevo telefono */
					lista_contactos.get(posicion).telefono=telefono;
					System.out.println("Datos modificados");
		}else{
			
			System.out.println("El nombre del contacto no existe");// comprueba si el nombre existe
		
			
			}
					break;
			
		}
	}

}
}
