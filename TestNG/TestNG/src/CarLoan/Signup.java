package CarLoan;


public class Signup {
	
	@org.testng.annotations.Test
	public void SignUpDetails()
	{
		System.out.println("User Entered all the correct data and able to signup on our platform");
	}
	
	@org.testng.annotations.Test
	public void afterSignup()
	{
		System.out.println("User is Logged IN automatically and able to see the dashboard");
	}

}
