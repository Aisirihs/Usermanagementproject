package com.example.usermanager.jmx;

public class UserStats implements UserStatsMBean {
	private int count=0;
    @Override
    public int getActiveUserCount() {
        return count++;
    }
}


