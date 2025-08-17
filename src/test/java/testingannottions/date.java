package testingannottions;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class date {
	public static void main(String[] args) {
		LocalDateTime now = LocalDateTime.now();
		String format1 = now.format(DateTimeFormatter.ISO_DATE_TIME);
		String format2 = now.atZone(ZoneId.of("GMT")).format(DateTimeFormatter.RFC_1123_DATE_TIME);
		String format3 = now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss", Locale.ENGLISH));

		System.out.println(format1);
		System.out.println(format2);
		System.out.println(format3);
	}

}
/*
 * username=driver.findElement(By.xpath("//input[@placeholder='Email']"));
 * 
 * password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
 * loginbtn=driver.findElement(By.xpath("//div[text()='Login']"));
 */
