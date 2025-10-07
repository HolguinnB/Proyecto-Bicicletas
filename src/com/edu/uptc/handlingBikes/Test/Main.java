package com.edu.uptc.handlingBikes.Test;
import com.edu.uptc.handlingBikes.enums.ETypeFile;
import com.edu.uptc.handlingBikes.model.Bike;
import com.edu.uptc.handlingBikes.persistence.*;
public class Main {

	public static void main(String[] args) {
		
		HandlingPersistenceBike persistenceBike = new HandlingPersistenceBike();
		
		Bike bike = new Bike("001", "BMX", "amarillo", 
				"todo terreno", "2024", 2000000);
		Bike bike2 = new Bike("002", "GW", "gris", 
				"todo terreno", "2024", 3000000);
		Bike bike3 = new Bike("003", "WILER", "rojo", 
				"todo terreno", "2024", 4000000);
		Bike bike4 = new Bike("004", "CLIFF", "cafe", 
				"todo terreno", "2024", 5000000);
		Bike bike5 = new Bike("001", "BMX", "negro", 
				"todo terreno", "2024", 6000000);
		
		persistenceBike.addBike(bike);
		persistenceBike.addBike(bike2);
		persistenceBike.addBike(bike3);
		persistenceBike.addBike(bike4);
		persistenceBike.addBike(bike5);
		
		persistenceBike.dumpFile(ETypeFile.PLAIN);
		persistenceBike.dumpFile(ETypeFile.CSV);
		persistenceBike.dumpFile(ETypeFile.JSON);
		persistenceBike.dumpFile(ETypeFile.XML);
		System.out.println("hecho");
		
		
	}

}
