package com.edu.uptc.handlingBikes.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

import com.edu.uptc.handlingBikes.enums.ETypeFile;
import com.edu.uptc.handlingBikes.model.Bike;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceBike;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceBike;
import com.edu.uptc.handlingBikes.model.*;

class HandlingPersistenceBikesTestXML {


	private HandlingPersistenceBike handlingPersistenceBike =
			new HandlingPersistenceBike(); 
	@Test
	void test() {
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
		
		this.handlingPersistenceBike.addBike(bike);
		this.handlingPersistenceBike.addBike(bike2);
		this.handlingPersistenceBike.addBike(bike3);
		this.handlingPersistenceBike.addBike(bike4);
		this.handlingPersistenceBike.addBike(bike5);
		this.handlingPersistenceBike.dumpFile(ETypeFile.XML);
	}
	
	@Test
	void test2() {
		/* Simular el cierre cierre del programa */
		this.handlingPersistenceBike.setListBikes(new ArrayList<>());
		Assert.assertTrue(this.handlingPersistenceBike.getListBikes().isEmpty());
		this.handlingPersistenceBike.loadFile(ETypeFile.XML);
		Assert.assertEquals(5, this.handlingPersistenceBike.getListBikes().size());
		Assert.assertEquals("amarillo", 
				this.handlingPersistenceBike.getListBikes().get(0).getColor());
	}



}
