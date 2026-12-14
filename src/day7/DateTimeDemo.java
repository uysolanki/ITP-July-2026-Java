package day7;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateTimeDemo {
public static void main(String[] args) {
	
	LocalDate date = LocalDate.now();
	System.out.println(date);
	
	String formatted=date.format(DateTimeFormatter.ofPattern("EEEE, ddMMyyyy"));
	System.out.println(formatted);
	
	
	LocalDate subscriptionExpiryDate=LocalDate.of(2026, 12, 25);
	LocalDate todayDate=LocalDate.now();
	
	if(todayDate.isAfter(subscriptionExpiryDate))
		System.out.println("Please renew Subscription");
	else
		System.out.println("Valid");
	
}
}
