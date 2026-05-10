package com.nms.fi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LambdaExpr1 {

	public static void main(String[] args) {
		
		List<Integer> intList = new ArrayList<Integer>();
		
		intList = Arrays.asList(1,2,3,4,5);
		
		
		intList.forEach( (n) -> System.out.println(n*n));

	}

}
