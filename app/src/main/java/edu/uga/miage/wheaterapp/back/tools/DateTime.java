package edu.uga.miage.wheaterapp.back.tools;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTime {
	public static final Date date = new Date();
	
	public static String Now() {
		DateFormat format = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        return format.format(date);
	}
}
