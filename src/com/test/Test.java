package com.test;

import java.util.ArrayList;

public class Test {
	
	public static void main(String[] args) {
		
		ArrayList<String> list  = new ArrayList<>();
		
		list.add("shubham");
		list.add("anoop");
		list.add("raj");
		
 StringBuilder sb = new StringBuilder();

	    for (int   i = 0; i <   list.size(); i++) {
	    	
	    	 
            sb.append(list.get(i) .toUpperCase());         
     if (i < list.size() - 1) {
    	 
    	 
                sb.append(",");
            }
        }
	    
	  System.out.println(sb.toString());
	
	}

}
