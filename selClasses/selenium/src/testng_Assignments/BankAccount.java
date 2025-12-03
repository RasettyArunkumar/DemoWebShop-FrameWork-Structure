package testng_Assignments;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class BankAccount {
@Test(priority=1,invocationCount=3)
public void createAccount() {
	Reporter.log("Account created...!",true);
}


@Test(priority=2,invocationCount=4,threadPoolSize=4)
public void exitAccount() {
	Reporter.log("Account is exited....!",true);
}

@Test(priority=3,enabled=false)
public void deleteAccount() {
	Reporter.log("Account is deleted.!",true);
}
}
