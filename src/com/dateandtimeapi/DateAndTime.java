package com.dateandtimeapi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateAndTime {
public static void main(String[] args) {
	LocalDate today = LocalDate .now();
	System.out.println(today);
	System.out.println(today.getYear());
	System.out.println(today.getDayOfMonth());
	System.out.println(today.getDayOfYear());
System.out.println(	today.getDayOfWeek());
System.out.println(today.lengthOfMonth());
System.out.println(today.lengthOfYear());
System.out.println(today.plusYears(2));
System.out.println(today.plusDays(10));
System.out.println(today.minusYears(4));
System.out.println(today.minusMonths(1));
System.out.println(today.isAfter(today));
System.out.println(today.isBefore(today));
System.out.println(today.isLeapYear());

//create custom date
LocalDate dob = LocalDate .of(2025, 04,30);
System.out.println(dob);


LocalTime time = LocalTime.now();
System.out.println(time);
System.out.println(time.getHour());
System.out.println(time.getMinute());
System.out.println(time.getSecond());
System.out.println(time.getNano());
System.out.println(time.plusHours(2));
System.out.println(time.minusMinutes(2));
System.out.println(time.minusSeconds(20));

//create custom time
LocalTime time1 = LocalTime.of(10, 9, 12, 321);
System.out.println(time1);

LocalDateTime dateAndTime =LocalDateTime.now();
System.out.println(dateAndTime);
System.out.println(dateAndTime.getYear());


DateTimeFormatter pattern = DateTimeFormatter.ofPattern("dd-MM-yyyy" /* or "yyyy-MM-dd" */);
System.out.println(today.format(pattern));

LocalDate date = LocalDate.parse("2025-08-25");
System.out.println(date);


// age  crcalculates
Period age = Period.between(dob, today);
System.out.println(age.getYears());

//find days between two dates
long days = ChronoUnit.DAYS.between(dob,today);
System.out.println(days);

}

}
