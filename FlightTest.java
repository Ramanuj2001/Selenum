package FlightTest;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class FlightTest {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver ();
		
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		//Validate title
		 String title = driver.getTitle();
		 
		 if(!title.contains("Practice Page"))
		 {
			 System.out.println("Incorrect Title");
			
		 }
		 Thread.sleep(2000);
		 
	//Select Round trip
		 
		 WebElement roundTrip = driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1"));
		 
		 roundTrip.click();
		 
		 if(! roundTrip.isSelected()) {
			 System.out.println("Round trip is  not selected");
		 }
		 Thread.sleep(2000);
		 //Type Del from
		 
		 WebElement SelectDel = driver.findElement(By.id("driver.findElement"));
           
		 SelectDel.click();
		 
		 driver.findElement(By.xpath("//a[text () =' Delhi (DEL)']")).click();
		 Thread.sleep(2000);
		 
		 //Departure Date
		 driver.findElement(By.cssSelector(".ui-state-default")).click();
		 
		 //Senio citizens
		 
		
		 WebElement CheckBox = driver.findElement(By.id("ctl00_mainContent_chk_SeniorCitizenDiscount"));
		 CheckBox.click();
		 if(! CheckBox.isSelected()) {
			 System.out.println("CheckBox is  not selected");
		 }
		 Thread.sleep(2000);
		 //select Passenger
		 driver.findElement(By.id("divpaxinfo")).click();   //hrefIncAdt
		 
		 WebElement Increment = driver.findElement(By.id("hrefIncAdt"));
		 
		 for(int i =0;i<=2;i++) {
			 Increment.click();
		 }
		 
		 String text = driver.findElement(By.id("divpaxinfo")).getText();
		
		 if(!text.equals(3)) {
			 System.out.println("passenger incorrect");
			 Thread.sleep(2000);
		 }
		 
		 //Screenshot 
		 
		 //Scroll to bootom
		 
		 
		 
		 
	}

	}


