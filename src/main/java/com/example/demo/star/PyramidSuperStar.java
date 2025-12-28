package com.example.demo.star;

public class PyramidSuperStar {

	public static void main(String[] args) {
	    int height = 5;

	    for (int rowIndex = 1; rowIndex <= height; rowIndex++) {

	        // print spaces
	        for (int i = 0; i < height - rowIndex; i++) {
	            System.out.print(" ");
	        }

	        // print stars
	        for (int i = 0; i < 2 * rowIndex - 1; i++) {
	            System.out.print("*");
	        }

	        System.out.println();
	    }
	}

}
