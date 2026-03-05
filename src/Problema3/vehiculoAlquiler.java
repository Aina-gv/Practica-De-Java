package Problema3;

public class vehiculoAlquiler {
public String matricula;
public int plazas;
public float peso;
public String vehiculo; //coche, minibus, furgoneta y camión 

public vehiculoAlquiler(String matricula_introducida, int plazas_introducidas, float peso_introducido, String vehiculo_introducido) {
	this.matricula= matricula_introducida;
	this.plazas=plazas_introducidas;
	this.peso= peso_introducido;
	this.vehiculo=vehiculo_introducido;
	
			
}

public float calcularprecio(int dias) {//metodo que se ejecuta sobre los objetos de vehiculoAlquiler para calcular el precio de caso
	float precioalquiler=50*dias;//componente base
	switch (this.vehiculo) { //para que en funcion del tipo de vehiculo aplicamos el alquiler que le corresponda
	case "coche":
		precioalquiler+=(1.5*dias)+(1.5*this.plazas);
		break;
	case "minibus":
		precioalquiler+=(2*this.plazas);
		break;
	case "furgoneta":
		precioalquiler+=(this.peso*20);
		break;
	case "camión":
		precioalquiler+=(this.peso*20)+40;
		break;
	
		
	
	} return precioalquiler;
}


}
