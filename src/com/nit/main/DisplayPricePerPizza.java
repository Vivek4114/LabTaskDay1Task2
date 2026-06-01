package com.nit.main;

import java.io.File;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.sbeans.PizzaOrderBillGenerator;

public class DisplayPricePerPizza {

	public static void main(String[] args) {
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nit/config/Appconfiguration.xml");
		
		PizzaOrderBillGenerator pobg = (PizzaOrderBillGenerator) ctx.getBean("pobg");
		System.out.println(pobg.generateBill());

	}

}	
