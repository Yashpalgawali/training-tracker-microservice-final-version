package com.example.demo;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.example.demo.service.impl.DataService;
import com.example.demo.service.impl.SomeBusinessServImpl;

class SomeBusinessImplTest {

	@Test
	void test() {
		DataServiceStub dataServiceStub = new DataServiceStub();
		SomeBusinessServImpl someBusinessServImpl = new SomeBusinessServImpl(dataServiceStub);
		var data = someBusinessServImpl.findTheGreatestFromAllData();
		assertThat(data).isEqualTo(17);
		 
	}

}

class DataServiceStub implements DataService {

	@Override
	public int[] retrieveAllData() {
		// TODO Auto-generated method stub
		return new int[] { 10, 15, 17 };
	}

}
