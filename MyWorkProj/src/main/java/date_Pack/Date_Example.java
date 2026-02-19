package date_Pack;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZonedDateTime;

public class Date_Example {
	public static void main(String[] args) {
		LocalDate date = LocalDate.now();
		System.out.println(date);// 2026-01-22

		LocalTime time = LocalTime.now();
		System.out.println(time);// 23:49:29.636888900

		LocalDateTime dateTime = LocalDateTime.now();
		System.out.println(dateTime);// 2026-01-22T23:50:36.009079900

	}
}
