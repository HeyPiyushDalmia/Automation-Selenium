package Bids;

public class BidConvertandViewed {
	
	@org.testng.annotations.AfterSuite
	public void afterSuiteOperation()
	{
		System.out.println("Executing after the suite : afterSuiteOperation() ");

	}
	
	

	@org.testng.annotations.Test
	public void convertBidOption()
	{
		System.out.println("Convert bid option is present in the table");
	}
	
	@org.testng.annotations.Test(groups=("smoke"))
	public void clientViewedBid()
	{
		System.out.println("Client viewed drop down column is present is table");
	}
	
	@org.testng.annotations.Test(dataProvider="getData")
	public void clientViewedBidStaus(String username , String password)
	{
		System.out.println("User is able to mark the bid as client viewed yes and no");
		System.out.println(username);
		System.out.println(password);
	}
	
	@org.testng.annotations.AfterMethod
	public void afterMethodOperation()
	{
		System.out.println("After Method Operations");

	}
	@org.testng.annotations.BeforeMethod
	public void beforeMethodOperation()
	{
		System.out.println("Before Method Operations");

	}
	
	@org.testng.annotations.DataProvider
	public Object[][] getData()
	{
		Object[][] data = new Object[3][2];
		data[0][0]="firstUserName";
		data[0][1]="firstPasssword";
		
		data[1][0]="secondUserName";
		data[1][1]="secondPasssword";
		
		
		data[2][0]="thirdUserName";
		data[2][1]="thirdPasssword";
		
		return data;
	}
}
