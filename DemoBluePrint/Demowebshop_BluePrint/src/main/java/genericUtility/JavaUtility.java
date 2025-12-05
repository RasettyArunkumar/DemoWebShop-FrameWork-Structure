package genericUtility;

import java.time.LocalDateTime;
import java.util.Random;

public class JavaUtility {

	public String getSystemTime() {
		String time=LocalDateTime.now().toString().replace(":", "-");
		return time;
	}
	
	public int randomNum() {
		Random r=new Random();
		return r.nextInt(10000);
	}
}
