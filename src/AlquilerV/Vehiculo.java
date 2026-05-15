package AlquilerV;

/*El problema: Una agencia alquila distintos tipos de vehículos (Autos y Motos). Queremos calcular cuánto le costará a 
 * un cliente alquilar un vehículo por una cantidad específica de días.
Todos los vehículos tienen una marca y una tarifa base diaria.
Los Autos pueden incluir un seguro a todo riesgo que suma un costo extra por día.
Las Motos tienen un recargo si son de alta cilindrada (mayor a 500cc) por el desgaste.*/

public abstract class Vehiculo {
	
	private String marca;
	private Double tarifa;
	private int dias;
	
	public Vehiculo(String marca, Double tarifa, int dias) {
		this.marca=marca;
		this.tarifa=tarifa;
		this.dias=dias;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public Double getTarifa() {
		return tarifa;
	}

	public void setTarifa(Double tarifa) {
		this.tarifa = tarifa;
	}
	public int getDias() {
		return dias;
	}

	public void setDias(int dias) {
		this.dias = dias;
	}
	public abstract double calcularAlquiler();
	
	
	@Override
	public String toString() {
		return "Vehiculos marca=" + marca + ", tarifa=" + tarifa + ", dias= " + dias + " el precio a pagar por el alquiler es: "  + calcularAlquiler();
	}	
	
	
	
	
	
}
