package Bids;

public class BidsCreation {
	
	@org.testng.annotations.Parameters({"URL"})
	@org.testng.annotations.Test
	public void addBidIcon(String urlname)
	{
		System.out.println("Add Bid Icon is present on the UI");
		System.out.println(urlname);
	}

@org.testng.annotations.Test(groups=("smoke"))
public void bidCreationPopUp()
{
	System.out.println("Pop up is visible for Creation of a Bid");
}

@org.testng.annotations.BeforeSuite
public void beforeSuiteOperation()
{
	System.out.println("Executing before the suite");

}

@org.testng.annotations.Test
public void bidCreatedSuccess()
{
	System.out.println("User is able to create a bid successfully and data is visible in the table");
}



}
