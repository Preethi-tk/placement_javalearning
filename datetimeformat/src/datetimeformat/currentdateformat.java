package datetimeformat;
import java.time.*;
import java.time.format.*;
public class currentdateformat {

	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
DateTimeFormatter f=DateTimeFormatter.ofPattern("dd-MM-yyyy");
System.out.println(date.format(f));
	}

}
