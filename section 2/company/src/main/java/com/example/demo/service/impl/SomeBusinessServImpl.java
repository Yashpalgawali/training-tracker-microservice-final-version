package com.example.demo.service.impl;

public class SomeBusinessServImpl {

	private DataService dataService;
	
	public SomeBusinessServImpl(DataService dataService) {
		super();
		this.dataService = dataService;
	}

	public int findTheGreatestFromAllData() {
		
		int[] allData = dataService.retrieveAllData();
		
		int greatestValue = Integer.MIN_VALUE;
		
		for(int value : allData) {
			if(value > greatestValue) {
				greatestValue = value;
			}
		}
		return greatestValue;
	}
}

//interface DataService{
//	int [] retrieveAllData();
//}