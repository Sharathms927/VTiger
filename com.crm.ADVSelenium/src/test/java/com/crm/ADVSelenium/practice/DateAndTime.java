package com.crm.ADVSelenium.practice;

import java.util.Calendar;
import java.util.Date;

import com.crm.ADVSelenium.GenericLibrrary.JavaUtility;

public class DateAndTime {
	public static void main(String[] args) {
		JavaUtility ju = new JavaUtility();
        String Date = ju.getDateAndTime("dd-MM-yyyy ");
        String Time = ju.getDateAndTime("HH:mm:ss ");
        System.out.println(Date);
        System.out.println(Time);
		 
	}

}
