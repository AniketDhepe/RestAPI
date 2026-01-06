package RestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.JSONflle;
import io.restassured.path.json.JsonPath;

public class dummyJson {
	  JsonPath js= new JsonPath(JSONflle.DummyJSON());
	  int count;
	  int Amount;
      @Test(priority = 1)
      public void CourseCount() {
    	
    	  //Printing number od courses
    	  
    	  int count = js.getInt("courses.size()");
    	  System.out.println(count);
      }
    	  //purchase AMOUNT
      @Test(priority = 2)
     public void courseAmount() {
    	  int Amount= js.getInt("dashboard.purchaseAmount");
    	  System.out.println(Amount);
     }
    	  //title of  courses
      @Test(priority = 3)
     public void CourseTitleAndCopies() {
    	  System.out.println("...............................................");
    	  
    	 for(int i=0; i<count;i++) {
    		String title= js.get("courses["+i+"].title");
    		System.out.println(title);
    	 
    		if(js.get("courses["+i+"].title").equals("RSA")) {
    			int copies= js.getInt("courses["+i+"].copies");
    			System.out.println(copies);
    			break;
    			
    			}}
     }
      @Test(priority = 4)
     public void sumofAmount() {
    		int sum =0;
    		for(int j=0;j<count;j++) {
    			int copies= js.getInt("courses["+j+"].copies");
    			int price= js.getInt("courses["+j+"].price");
    			
    			int total=copies*price;
    			 
    			sum= sum+total;
    			System.out.println(sum);
    			
    		}
    		Assert.assertEquals(sum, Amount,"Failed");
    		 
    	 }
}
      
	


