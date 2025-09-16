package Pages;
import org.openqa.selenium.By;
import My_Framework.seleniumFramework;
import java.time.Duration;

public class Cart {
    seleniumFramework obj;
    private final By Cart_locator = By.cssSelector("div.shop-menu>ul>li:nth-of-type(3)>a");
    private final By Check_out_locator = By.cssSelector("a.check_out");
    private final By Verify_locator = By.cssSelector("tr.cart_menu>.image");
    private final By Login_locator = By.cssSelector("p>a[href='/login']");
    private final By Address_locator = By.cssSelector("div.step-one:nth-of-type(2) > h2.heading");
    private final By Review_locator = By.cssSelector("div.step-one:nth-of-type(4) > h2.heading");
    private final By textArea_locator = By.cssSelector("textarea.form-control");
    private final By placeOrder_button_locator = By.cssSelector("a[href='/payment']");
    private final By Name_locator = By.cssSelector("input[name='name_on_card']");
    private final By CardNumber_locator = By.cssSelector("input[name='card_number']");
    private final By cvc_locator = By.cssSelector("input[name='cvc']");
    private final By expiredYear_locator = By.cssSelector("input[name='expiry_month']");
    private final By expiredMonth_locator = By.cssSelector("input[name='expiry_year']");
    private final By payButton_locator = By.cssSelector("button#submit");
    private final By SucessOrder_locator = By.cssSelector("h2.title>b");
    private final By confirmOrder_locator = By.cssSelector("a[data-qa='continue-button']");
    private final By delete_product_locator = By.cssSelector("a[data-product-id='1']");
    private final By quantity_of_product1_locator =By.cssSelector("tr#product-1>td.cart_quantity>button");
    private final By address_delivery_locator = By.cssSelector("ul#address_delivery>li:nth-of-type(7)");
    private final By address_billing_locator =By.cssSelector("ul#address_invoice>li:nth-of-type(7)");
    private final By downloadInvoice_locator =By.cssSelector("a[href='/download_invoice/2900']");
    
    public Cart(seleniumFramework obj) {
        this.obj=obj;
    }
    
    public void GoCart(){
        obj.click(Cart_locator);
    }
    
    public String VerifyCart(){
        String actual_text = obj.getText(Verify_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    
    public void checkOut(){
        obj.click(Check_out_locator);
        obj.click(Login_locator);
    }
    
    public void checkOut2(){
        obj.click(Check_out_locator);
        //obj.click(Login_locator);
    }
    
    public String finalCheckOut(){
        //obj.click(Check_out_locator);
        obj.scrollToElement(placeOrder_button_locator);
        obj.sendKeys(textArea_locator, "dood");
        obj.click(placeOrder_button_locator);
        //System.out.println("good");
        obj.sendKeys(Name_locator, "abdo");
        obj.sendKeys(CardNumber_locator, "5");
        obj.sendKeys(cvc_locator, "311");
        obj.sendKeys(expiredMonth_locator, "12");
        obj.sendKeys(expiredYear_locator, "2023");
        obj.click(payButton_locator);
        String actual_text = obj.getText(SucessOrder_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String Verify_CheckOut(){
        obj.click(Check_out_locator);
        String Check = "Failed";
        String actual_text1 = obj.getText(Address_locator);
        obj.scrollToElement(Review_locator);
        String actual_text2 = obj.getText(Review_locator);
        
        if(("Address Details".equals(actual_text1))&& "Review Your Order".equals(actual_text2)){
            Check = "Done";
        }
        return Check;
    }
    public void confirmedOrder(){
        obj.click(confirmOrder_locator);
    }
    public String deleteProducts() throws InterruptedException{
        String Check = "Failed";
        String actual_textB = obj.getText(quantity_of_product1_locator);
        int quantityB = Integer.parseInt(actual_textB);
        obj.click(delete_product_locator);
//        obj.implicitWait(4);
        Thread.sleep(4000);
        String actual_textA = obj.getText(quantity_of_product1_locator);
        int quantityA = Integer.parseInt(actual_textA);
        
        if((quantityB - quantityA) == 1){
            Check = "Done";
        }
        
        return Check;
    }
    public String verifyAddress(){
        String Check = "Failed";
        String actual_textB = obj.getText(address_delivery_locator);
        String actual_textA = obj.getText(address_billing_locator);
        if("India".equals(actual_textA) && "India".equals(actual_textB)){
            Check = "Done";
        }
        
        return Check;
    }
    public void downloadInvoice(){
        obj.click(downloadInvoice_locator);
    }
}
