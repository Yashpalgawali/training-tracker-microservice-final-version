package com.example.demo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import com.example.demo.service.impl.DataService;
import com.example.demo.service.impl.SomeBusinessServImpl;

class SomeBusinessImplMockTest {

	@Test
	void test() {
		DataService dataServiceMock = mock(DataService.class);
		
//		dataServiceMock.retrieveAllData() => new int[] {12,15,17};
		
		when(dataServiceMock.retrieveAllData()).thenReturn(new int[] {10, 15, 17}) ;
		
		SomeBusinessServImpl someBusinessServImpl = new SomeBusinessServImpl(dataServiceMock);
		var data = someBusinessServImpl.findTheGreatestFromAllData();
		assertThat(data).isEqualTo(17);
		 
	}

}
//
//class DataServiceStub implements DataService {
//
//	@Override
//	public int[] retrieveAllData() {
//		// TODO Auto-generated method stub
//		return new int[] { 10, 15, 17 };
//	}
//
//}
