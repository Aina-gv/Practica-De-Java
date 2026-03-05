package Problema1;

public class vehiculo {
public String matricula;
public String estado;
public conductor conductor;

public vehiculo(String matricula_introducida) {
	this.matricula = matricula_introducida;
	this.estado = "disponible";
	this.conductor= null;//durante la ejecucion del programa el null se cambia a un conductor que existe
	
}
}
