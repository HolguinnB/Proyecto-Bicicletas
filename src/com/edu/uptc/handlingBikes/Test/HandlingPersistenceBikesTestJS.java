package com.edu.uptc.handlingBikes.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

import com.edu.uptc.handlingBikes.enums.ETypeFile;
import com.edu.uptc.handlingBikes.model.Bike;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceBike;

class HandlingPersistenceBikesTestJS {



	private HandlingPersistenceBike handlingPersistenceBikes = 
			new HandlingPersistenceBike();
		
		@Test
		void test() {
			this.scenarieOne();
			this.handlingPersistenceBikes.dumpFile(ETypeFile.JSON);
			
		}
		
		@Test
		void test2() {
			this.scenarieTwo();
			Assert.assertEquals(4, 
					this.handlingPersistenceBikes.getListBikes().size());
		
		}
		
		private void scenarieTwo() {
			/* Simulaci�n de que la persona cerr� el programa */
			this.handlingPersistenceBikes.setListBikes(new ArrayList<>());
			
			Assert.assertTrue(this.handlingPersistenceBikes.getListBikes()
					.isEmpty());
			
			/* Simulaci�n de que la persona volvi� a ejecutar el programa */
			this.handlingPersistenceBikes.loadFile(ETypeFile.JSON);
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
			
			this.handlingPersistenceBikes.addBike(bike);
			this.handlingPersistenceBikes.addBike(bike2);
			this.handlingPersistenceBikes.addBike(bike3);
			this.handlingPersistenceBikes.addBike(bike4);
			this.handlingPersistenceBikes.addBike(bike5);
		}

}
