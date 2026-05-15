package AlquilerV;

public class Moto extends Vehiculo {

	private boolean altacilindrada;
	
	public Moto(String marca, Double tarifa, int dias, boolean altacilindrada) {
		super(marca, tarifa, dias);
		this.altacilindrada=altacilindrada;
	}

	public boolean isCilindrada() {
		return altacilindrada;
	}

	public void setCilindrada(int cilindrada) {
		this.altacilindrada = altacilindrada;
	}
	
	@Override
	public double calcularAlquiler() {
		
		double coste = getTarifa() * getDias();		
		
		if(isCilindrada()) {
			coste += (100 * getDias());
		}

		return coste;
	}

}
