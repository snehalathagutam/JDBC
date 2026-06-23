package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CarDriver {

	public static void main(String[] args) {
		Car c1=new Car("BMW","White",90000);
		Car c2=new Car("MARUTHI","BLACK",120000);
		Car c3=new Car("SONATA","GREY",80000);
		Car c4=new Car("SUZUKI","RED",40000);
		
		List<Car> list =new ArrayList<>();
		
		list.add(c1);
		list.add(c2);
		list.add(c3);
		list.add(c4);
		
		for(Car cr:list)
		{
			System.out.println(cr);
		}
		
		Comparator<Car> c=new Comparator<>()
				{

					@Override
					public int compare(Car o1, Car o2) {
						if( o1.price<o2.price)
						{
							return -1;
						}
						else if(o1.price>o2.price)
						{
							return 1;
						}
						return 0;
					}
			
				};
				
				Collections.sort(list,c);
				
				for(Car car:list)
				{
					System.out.println(car);
				}
		
	}

}
