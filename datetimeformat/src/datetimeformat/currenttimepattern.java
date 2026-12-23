package datetimeformat;
import java.time.*;
import java.time.format.*;
public class currenttimepattern {

	public static void main(String[] args) {
		LocalTime time=LocalTime.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("hh:mm:ss a"); // a represent the AM or PM 
		// hh:mm:ss  --->normal time 
		//HH:MM:SS ---> railway time
		System.out.println(time.format(f));

	}

}
