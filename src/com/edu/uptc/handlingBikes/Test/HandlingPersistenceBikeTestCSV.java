package com.edu.uptc.handlingBikes.Test;

import java.util.ArrayList;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

import com.edu.uptc.handlingBikes.enums.ETypeFile;
import com.edu.uptc.handlingBikes.model.Bike;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceBike;

class HandlingPersistenceBikeTestCSV {


	private HandlingPersistenceBike handlingPersitenceBike
 		= new HandlingPersistenceBike();

	@Test
	void test() {
		this.scenarieOne();
		this.handlingPersitenceBike.dumpFile(ETypeFile.CSV);
	}
	
	@Test
	void test2() {
		this.scenarieTwo();
		Assert.assertEquals(4, 
				this.handlingPersitenceBike.getListBikes().size());
	}
	
	private void scenarieTwo() {
		/* Simulaci�n de que la persona cerr� el programa */
		this.handlingPersitenceBike.setListBikes(new ArrayList<>());
		
		Assert.assertTrue(this.handlingPersitenceBike.getListBikes()
				.isEmpty());
		
		/* Simulaci�n de que la persona volvi� a ejecutar el programa */
		this.handlingPersitenceBike.loadFile(ETypeFile.CSV);		
	}
	
	private void scenarieOne() {		        
			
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
		
		this.handlingPersitenceBike.addBike(bike);
		this.handlingPersitenceBike.addBike(bike2);
		this.handlingPersitenceBike.addBike(bike3);
		this.handlingPersitenceBike.addBike(bike4);
		this.handlingPersitenceBike.addBike(bike5);
	}




}
