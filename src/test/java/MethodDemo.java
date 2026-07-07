
public class MethodDemo {
	
	public static void main(String[] args)
	{
		MethodDemo d = new MethodDemo();
		String name  = d.getData();
		System.out.println(name);
	}
	
	public String getData()
	{
		System.out.println("GetData Method");
		return "Piyush Dalmia";
	}

}
