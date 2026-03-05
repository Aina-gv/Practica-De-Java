package Problema3;

import java.awt.Color;//la libreria de los colores!!
import java.awt.event.ActionEvent;//la libreria de eventos y acciones de los botones(el action listener llama a este metodo)
import java.awt.event.ActionListener;//la libreria que permite comprobar con que elemento se ha interactuado 
import java.util.ArrayList;

import javax.swing.*;//la libreria para las interfaces graficas de java, se pone un * para tomar todas las funciones de las librerias 

public class Main extends JFrame implements ActionListener/*se pone aqui el action listener para que el main pueda 
*ver las interacciones del raton, el extends JFrame sirve
* para que nuestra clase main tome el comportamiento de la libreria JFrame
* y asi podamos usar sus metodos*///escucha las interacciones del programa y eso nos sirve para poner funciones a los botones

{
	ArrayList<vehiculoAlquiler> lista_vehiculoAlquiler = new ArrayList<vehiculoAlquiler>(); /*creación de una lista que luego tendra los vehiculos,
	*se inicializa aqui para que el metodo action performed pueda usarlo */
	
JTextArea textoinformacion = new JTextArea("Seleccione opción");//funcion constructor de los textos (creamos el objeto textoinformacion para poder utilizar todas las funciones de los textos) y fijamos el texto que mostrara.
JButton añadir = new JButton();//para que el metodo de accion performed pueda usar el boton añadir 
JButton obtener = new JButton();//para que el metodo de accion performed pueda usar el boton obtener 
JButton mostrar = new JButton();//para que el metodo de accion performed pueda usar el boton mostrar
public static void main(String[] args) {
	new Main();//esta llamando al constructor de la clase main(justo el de debajo)para aplicar sus funciones y crear la interfaz
}
public Main() { //es el constructor de la interfaz al que hemos hecho referncia en el main para construir la interfaz 
//ventana ;)
//todas las funciones de abajo son para darle un formato a la ventana
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//defino la forma en la que mi ventana se va a cerrar(la x arriba a la derecha)
setVisible(true);//para que la ventanita sea visible, para mostrarla(con true) u ocultar(con false) la ventanita
setSize(550,400);//para fijar el tamaño de la ventana (550 pixeles de anchura y 400 pixeles de altura)
setResizable(false);//para impedir que se pueda cambiar de tamaño la ventanita, por eso esta en false
setTitle("Ainara Alquileres");//para poner el nombre de la ventanita 
setLayout(null);//(null)para decidir yo la distribucion de los elementos 

// cajitas :o
JPanel botones = new JPanel();// funcion constructor de los paneles(cajitas) en java (creamos el objeto botones para poder utilizar todas las funciones de panel, este panel se usa para agrupar los botoncitos (lo de color burdeos))
JPanel informacion = new JPanel();//funcion constructor de los paneles(cajitas) en java (creamos el objeto informacion para poder utilizar todas las funciones de panel,este panel se usa para agrupar la infromacion (lo de color rosa palo)))
botones.setSize(160,400);//para fijar el tamaño de la cajita que agrupa los botones(lo de color burdeos)
informacion.setSize(390,400);//para fijar el tamaño de la cajita que agrupa la informacion(lo de color rosa palo)
informacion.setLocation(160,0);//se mueve 160 hacia la derecha(pq el de botones son 160 de largo) para que no se solape con la cajita de botones
botones.setBackground(new Color(84, 10, 44));//para poner el color a la cajita de botones
informacion.setBackground(new Color(239, 195, 202));//para poner el color a la cajita de informacion
add(botones);//para añadir la cajita de botones a la ventanita
add(informacion);//para añadir la cajita de info a la ventanita

//botones :) (va debajo de las cajitas pq el codigo se ejecuta linea linea y si no peta)
añadir.setSize(130,30);//para fijar el tamaño de los botoncitos
añadir.setLocation(5,5);//para fijar la posicion de los botoncitos
obtener.setSize(130,30);//para fijar el tamaño de los botoncitos (130 pixeles de ancho (hacia la derecha) y 30 de alto(hacia abajo))
obtener.setLocation(5,40);//para fijar la posicion de los botoncitos(el 5 es para la derecha en pixeles y el 40 para abajo en pixeles)
mostrar.setSize(130,30);//para fijar el tamaño de los botoncitos
mostrar.setLocation(5,76);//para fijar la posicion de los botoncitos
añadir.setText("Añadir vehículo");//para fijar el texto de cada boton
obtener.setText("Obtener precio");//para fijar el texto de cada boton
mostrar.setText("Mostrar precios");//para fijar el texto de cada boton
añadir.addActionListener(this);//para que los botones interactuen con el actionlistener, para poder leer el boton pulsado
obtener.addActionListener(this);//para que los botones interactuen con el actionlistener
mostrar.addActionListener(this);//para que los botones interactuen con el actionlistener
botones.add(añadir);//para añadir el boton a la cajita de botones
botones.add(obtener);//para añadir el boton a la cajita de botones
botones.add(mostrar);//para añadir el boton a la cajita de botones

//textos UwU
informacion.add(textoinformacion);//añadimos el texto en la cajita de informacion 
	}


	@Override 	//el override reescribe las funciones por defecto de ese metodo para permitir que haga lo que me interese
	public void actionPerformed(ActionEvent e) {/*metodo que se ejecuta con cada accion del raton 
	*como dar click, mover el raton
	*con este metodo vamos a ver que boton ha sido pulsado
	* y en funcion de eso darle funcionalidad
	*a esos botones(con este metodo los botones hacen algo) */
		String matricula_introducida="";//crea una variable donde se va a guardar la matricula, en primera instancia no tiene ningun valor
		boolean existe= false;/*esta variable se va a usar al momento de recorrer la lista 
		* para ver si en algun punto coincide lo introducido por el usuario con
		* lo que ya existe, en tal caso cambia a true, 
		* se reestablece a false esa variable al principio de cada caso
		* para poder realizar la comprobación de nuevo
		*/
		if (e.getSource()== añadir) {//compureba si lo que ha llamado a ese metodo ha sido el boton añadir y en caso de que lo sea se ejecuta 
			matricula_introducida =JOptionPane.showInputDialog("Introduzca la matricula");//muestra un dialogo con espacio para que el usuario pueda escribir
			for (int i=0 ; i < lista_vehiculoAlquiler.size(); i++) { /* el for se recorre la lista de vehículos paso paso y
				* en cada paso (if ->) comprueba si la matricula introducida ya existe comparandola con las
				*  que ya se encuentran en la lista
				*/
					if(lista_vehiculoAlquiler.get(i).matricula.equals(matricula_introducida)) {
						existe = true;/*tras comprobar que hay una coincidencia en lo introducido
						* por el usuario y lo ya existente en la lista
						* cambiamos el valor de existe a true para luego hacer acciones en base a su estado (true/false)*/
					}
				
			} 
				if(existe) {/*realiza acciones en base al estado de existe
					*si es true avisa al usuario y si es false proseguimos con el proceso de añadir vehiculo*/
					JOptionPane.showMessageDialog(null,"La matricula del vehículo ya existe");/*muestra un dialogo por pantalla
					*con un mensaje para informar al usuario*/
				
				}
				else{int plazas_introducidas =Integer.parseInt(JOptionPane.showInputDialog("Introduzca las plazas"));//muestra un dialogo con espacio para que el usuario pueda escribir
				int peso_introducido =Integer.parseInt(JOptionPane.showInputDialog("Introduzca el peso"));//muestra un dialogo con espacio para que el usuario pueda escribir
				String vehiculo_introducido =JOptionPane.showInputDialog("Introduzca el tipo de vehiculo (coche, minibus, furgoneta, camión)").toLowerCase();//muestra un dialogo con espacio para que el usuario pueda escribir

					
					lista_vehiculoAlquiler.add(new vehiculoAlquiler(matricula_introducida,plazas_introducidas,peso_introducido,vehiculo_introducido));//crea el vehiculo con los datos introducidos en caso de que no exista y lo añade a la lista
					JOptionPane.showMessageDialog(null,"Vehículo añadido");/*muestra un dialogo por pantalla
					*con un mensaje para informar al usuario*/}
			
		}
		
	if (e.getSource()==obtener) {//compureba si lo que ha llamado a ese metodo ha sido el boton obtener y en caso de que lo sea se ejecuta 
			 matricula_introducida= JOptionPane.showInputDialog("Introduce la matricula");//muestra un dialogo con espacio para que el usuario pueda escribir
			for (int i=0 ; i < lista_vehiculoAlquiler.size(); i++) { //se recorrre toda la lista para ver si la matricula introducida existe 
				if(lista_vehiculoAlquiler.get(i).matricula.equals(matricula_introducida)) {//si existe, mjuestra la info por pantalla
					int dias_introducidos =Integer.parseInt(JOptionPane.showInputDialog("Introduzca los días"));//muestra un dialogo con espacio para que el usuario pueda escribir
					textoinformacion.setText("Tipo de vehiculo: "+lista_vehiculoAlquiler.get(i).vehiculo+ //textoinformacion pasara a mostrar la info dle vehiculo existente 
							"\n Matricula del vehiculo:" +lista_vehiculoAlquiler.get(i).matricula+ 
							"\n Dias introducidos:" + dias_introducidos +
							"\n Precio del alquiler:" +lista_vehiculoAlquiler.get(i).calcularprecio(dias_introducidos));//mostramos el precio que tendria el alquiler del vehiculo mediante los calculos por el metodo calcularprecio
					//hace que ne la ventanita de textoinformacion aparezca esto
				}
			
			}
			
		}
	if (e.getSource()==mostrar) {//compureba si lo que ha llamado a ese metodo ha sido el boton mostrar y en caso de que lo sea se ejecuta 
		String acumuladordetexto="";//crea una variable donde se va a guardar la info de todos los vehiculos, en primera instancia no tiene ningun valor
		int dias_introducidos =Integer.parseInt(JOptionPane.showInputDialog("Introduzca los días"));//muestra un dialogo con espacio para que el usuario pueda escribir
		for (int i=0 ; i < lista_vehiculoAlquiler.size(); i++) { //se recorre toda la lista y vamos concatenando a la variable anterior(acumuladordetexto) la info de cada vehiculo para darle un formato de tabla
				
			acumuladordetexto+=    lista_vehiculoAlquiler.get(i).vehiculo+
					"\t " +lista_vehiculoAlquiler.get(i).matricula+ 
					"\t " +dias_introducidos+
					"\t " +lista_vehiculoAlquiler.get(i).calcularprecio(dias_introducidos)+ "\n";//lo va formateando como si fuera una tabla
		
		}
		
		textoinformacion.setText("Tipo \t matricula\t dias\tprecio\n "+
				acumuladordetexto);// cambiamos textoinformacion a la info que hemos ido concatenando (es la info que muestra textoinformacion)
	}
		
	}

}

