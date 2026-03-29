import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest {
    
    public static void main(String[] args) {
        WebDriver browser = new ChromeDriver();

        try {
            browser.get("https://www.saucedemo.com/");
            browser.manage().window().maximize();
            Thread.sleep(2000);
            
            //1. Login website
            loginStore(browser);
            Thread.sleep(5000);
            
            String productID="add-to-cart-sauce-labs-fleece-jacket";
            //2. Place order
            placeOrder(browser,productID);
            Thread.sleep(3000);
            //3. Do you want to place order again?
           
            browser.findElement(By.id("back-to-products")).click();
            productID="add-to-cart-test.allthethings()-t-shirt-(red)";
            placeOrder(browser,productID);
            Thread.sleep(3000);
            
            //Add to cart, then continue shopping
            browser.findElement(By.id("back-to-products")).click();
            Thread.sleep(3000);
            addMultipleProductsTocartAndPlaceOrder( browser,  "add-to-cart-test.allthethings()-t-shirt-(red)", "add-to-cart-sauce-labs-bike-light");
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            browser.quit();
        }
    }
    
	private static void addMultipleProductsTocartAndPlaceOrder(WebDriver browser, String productID, String product2) throws InterruptedException {
		addProductToCart(browser, productID);
		Thread.sleep(5000);
		 clickButton(browser, "continue-shopping");
		 Thread.sleep(5000);
		 addProductToCart(browser, product2);
		 Thread.sleep(5000);
		 
			
			//3. navigate checkout page
			navigateCheckoutPage(browser);
			Thread.sleep(8000);
	         
			//4. fill checkout details and move to overview page
			fillCheckoutDetails(browser);
			Thread.sleep(5000);
			
	         //5. Checkout: Overview page: finish or cancel
			clickButton(browser, "finish");
			Thread.sleep(3000);
		
		
    }
	private static void placeOrder(WebDriver browser, String productID) throws InterruptedException {
		// 2. Add product to cart
		addProductToCart(browser, productID);
		Thread.sleep(5000);
		
		//3. navigate checkout page
		navigateCheckoutPage(browser);
		Thread.sleep(8000);
         
		//4. fill checkout details and move to overview page
		fillCheckoutDetails(browser);
		Thread.sleep(5000);
		
         //5. Checkout: Overview page: finish or cancel
		clickButton(browser, "finish");
		Thread.sleep(3000);
	}

	private static void clickButton(WebDriver browser, String buttonId) {
		browser.findElement(By.id(buttonId)).click();
	}
	


	private static void fillCheckoutDetails(WebDriver browser) {
		try {
		WebElement first = browser.findElement(By.id("first-name"));
		first.sendKeys("Sona");
		Thread.sleep(1000);
		WebElement last= browser.findElement(By.id("last-name"));
		last.sendKeys("Hello");
			Thread.sleep(1000);
			
			browser.findElement(By.id("postal-code")).sendKeys("1234");
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		browser.findElement(By.id("continue")).click();
	}

	private static void navigateCheckoutPage(WebDriver browser) {
		browser.findElement(By.name("checkout")).click();
	}

	private static void addProductToCart(WebDriver browser, String productId) throws InterruptedException {
		browser.findElement(By.name(productId)).click();
		Thread.sleep(2000);
		browser.findElement(By.className("shopping_cart_link")).click();
	}

	private static void loginStore(WebDriver browser) throws InterruptedException {
		browser.findElement(By.id("user-name")).sendKeys("standard_user");
		
		browser.findElement(By.name("password")).sendKeys("secret_sauce");
		
		Thread.sleep(2000);
		browser.findElement(By.id("login-button")).click();
	}

    // Helper method for the "typing" effect
    public static void typeLikeAHuman(WebElement element, String text) throws InterruptedException {
        for (char c : text.toCharArray()) {
            element.sendKeys(String.valueOf(c));
            Thread.sleep(250); 
        }
    }
}