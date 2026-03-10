package com.crm.ADVSelenium.GenericLibrrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class JavaUtility {
	public String getDateAndTime(String pattern) {
		Calendar c= Calendar.getInstance();
		 Date d = c.getTime();
		 SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		 String data = sdf.format(d);
		 return data;
	}
	
}
