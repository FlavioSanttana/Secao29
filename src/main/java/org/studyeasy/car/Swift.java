package org.studyeasy.car;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.studyeasy.interfaces.Car;
import org.studyeasy.interfaces.Engine;

public class Swift implements Car {

	//@Autowired
	@Autowired(required = false)
	//@Qualifier("UnknownEngine")
	@Qualifier("V6Engine")
	Engine engine;
	
	@Override
	public void specs() {
		// TODO Auto-generated method stub
		//System.out.println("Hatback from Suzuki");
		System.out.println("Hatback from Suzuki with engine as: " + engine.specs());

	}

}
