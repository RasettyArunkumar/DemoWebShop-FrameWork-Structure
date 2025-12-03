package youTube;

import java.lang.reflect.InvocationTargetException;

public class WithOutNew {
	int i=20;

	
	public static void main(String[] args) throws InstantiationException, IllegalAccessException,
			IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
		WithOutNew won = WithOutNew.class.getDeclaredConstructor().newInstance();
		System.out.println(won.i);
	}
}
