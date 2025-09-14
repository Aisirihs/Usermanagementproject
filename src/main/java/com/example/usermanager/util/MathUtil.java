package com.example.usermanager.util;

public class MathUtil 
	{
	    public static int slowSum(int n) {
	        int sum = 0;
	        for (int i = 0; i < n; i++) {
	            try {
	                Thread.sleep(1); // simulate slow work
	            } catch (InterruptedException e) {
	                // ignore
	            }
	            sum += i;
	        }
	        return sum;
	    }
	}


