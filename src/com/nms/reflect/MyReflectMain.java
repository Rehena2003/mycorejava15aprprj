package com.nms.reflect;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class MyReflectMain {

	public static void main(String[] args) throws NoSuchMethodException, SecurityException, IllegalAccessException, InvocationTargetException {
		
		
		
		Constructor<MyReflect1> constructor = 
				
				MyReflect1.class.getConstructor();
		
		try {
			constructor.newInstance();
			constructor.newInstance();
		}
		catch (InstantiationException | IllegalAccessException | IllegalArgumentException 
				| InvocationTargetException e) {
			e.printStackTrace();
		}
		
		MyReflect1 obj1 = new MyReflect1();
		System.out.println("Total object created : " + MyReflect1.getCount());
		
		Method m = MyReflect1.class.getMethod("display");
		m.invoke(obj1);

	}

}
