package AlquilerV;

import java.util.ArrayList;
import java.util.List;

public class VehiculosTester {
	public static void main(String[] args) {
		
		List<Vehiculo> vhi = new ArrayList();

		vhi.add(new Coche("Citroen", 30.0, 15, true));
		vhi.add(new Moto("Ktm",40.0, 30, false ));
		
		for(Vehiculo vehi:vhi) {
		//System.out.println("El coche vale por "+ vehi.getDias() +" dias " + vehi.calcularAlquiler() + " euros");
			System.out.println(vehi.toString());
		}
		
		
		
	}

}
