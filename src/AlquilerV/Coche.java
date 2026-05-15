package AlquilerV;

public class Coche extends Vehiculo {
	
	private boolean seguro;
	
	public Coche(String marca, Double tarifa, int dias, boolean seguro ) {
		super(marca, tarifa, dias);
		this.seguro=seguro;
	}

	public boolean isSeguro() {
		return seguro;
	}

	public void setSeguro(boolean seguro) {
		this.seguro = seguro;
	}

	@Override
	public double calcularAlquiler() {
		
		 double coste = getTarifa() * getDias();
		
		 if(isSeguro()) {
			 coste += (20 * getDias() );
		 }
		 
		return coste;
	}
}
