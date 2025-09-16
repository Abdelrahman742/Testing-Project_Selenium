package Pages;
import org.openqa.selenium.By;
import My_Framework.seleniumFramework;

public class pageModel {
    seleniumFramework obj;
    private final String URL = "https://automationexercise.com";
    private final By Home_locator = By.cssSelector("div.shop-menu>ul>li:nth-of-type(1)>a");
    private final By End_scroll_locator = By.cssSelector("form>p");
    private final By sub_verify_locator = By.cssSelector("div.single-widget>h2");
    private final By Enter_Email_locator = By.cssSelector("input#susbscribe_email");
    private final By sub_button_locator = By.cssSelector("button#subscribe");
    private final By sucess_sub_locator = By.cssSelector("div.alert");
    private final By viewProduct_locator = By.cssSelector(".choose>ul>li>a[href='/product_details/1']");
    private final By verifyProduct_locator = By.cssSelector(".product-information>h2");
    private final By addProduct1_locator = By.cssSelector(".overlay-content>a[data-product-id='1']");
    private final By addProduct2_locator = By.cssSelector(".overlay-content>a[data-product-id='2']");
    private final By addProduct3_locator = By.cssSelector(".overlay-content>a[data-product-id='3']");
    private final By ContinueButton_locator = By.cssSelector("button.close-modal");
    private final By hovar_product1_locator=By.cssSelector(".col-sm-4>.product-image-wrapper>.single-products>.productinfo>a[data-product-id='1']");
    private final By hovar_product2_locator=By.cssSelector(".col-sm-4>.product-image-wrapper>.single-products>.productinfo>a[data-product-id='2']");
    private final By hovar_product3_locator=By.cssSelector(".col-sm-4>.product-image-wrapper>.single-products>.productinfo>a[data-product-id='3']");
    private final By womenPlus_locator = By.cssSelector("h4>a[href='#Women']");
    private final By VerifyCategory_locator = By.cssSelector(".left-sidebar>h2");
    private final By Dress_locator = By.cssSelector("a[href='/category_products/1']");
    private final By verify_womenDress_locator = By.cssSelector(".title");
    private final By verify_products_locator = By.cssSelector("ul>li>a[href='/products']");
    private final By MenPlus_locator = By.cssSelector("a[href='#Men']");
    private final By Tshirt_locator = By.cssSelector("a[href='/category_products/3']");
    private final By verify_menTshirt_locator = By.cssSelector("h2.title");
    private final By ScrollUp_locator = By.cssSelector(".item>.col-sm-6>h2");
    private final By Arrow_locator = By.cssSelector("a#scrollUp");
    
    public pageModel(seleniumFramework obj) {
        this.obj=obj;
    }
    
    public void intit(){
        obj.initializeBrowser();
    }
    public void close(){
        obj.closeBrowser();
    }
    public String GoHomePage(){
        obj.navigateToURL(URL);
        String actual_text = obj.getText(Home_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String scrollToSubscribtion(){
        obj.scrollToElement(End_scroll_locator);
        String actual_text = obj.getText(sub_verify_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String subcribe(){
        obj.sendKeys(Enter_Email_locator, "as@gm.com");
        obj.click(sub_button_locator);
        String actual_text = obj.getText(sucess_sub_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String viewProduct(){
        obj.click(viewProduct_locator);
        String actual_text = obj.getText(verifyProduct_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public void add_To_Cart_From_Home(){
        obj.moveToElement(hovar_product1_locator);
        obj.click(addProduct1_locator);
        obj.click(ContinueButton_locator);
        obj.moveToElement(hovar_product1_locator);
        obj.click(addProduct1_locator);
        obj.click(ContinueButton_locator);
        obj.moveToElement(hovar_product1_locator);
        obj.click(addProduct1_locator);
        obj.click(ContinueButton_locator);
        obj.moveToElement(hovar_product2_locator);
        obj.click(addProduct2_locator);
        obj.click(ContinueButton_locator);
        obj.moveToElement(hovar_product3_locator);
        obj.click(addProduct3_locator);
        obj.click(ContinueButton_locator);
    }
    public String categoryProducts(){
        String check = "Failed";
        String actual_text3 = obj.getText(VerifyCategory_locator);
        System.out.println("actual text is "+actual_text3);
        obj.moveToElement(womenPlus_locator);
        obj.click(womenPlus_locator);
        obj.click(Dress_locator);
        String actual_text = obj.getText(verify_products_locator);
        System.out.println("actual text is "+actual_text);
        String actual_text2 = obj.getText(verify_womenDress_locator);
        System.out.println("actual text is "+actual_text2);
        if("CATEGORY".equals(actual_text3) && " Products".equals(actual_text) && "WOMEN - DRESS PRODUCTS".equals(actual_text2)){
            check = "Done";
        }
        return check;
    }
    public String categoryProductsMen(){
        obj.click(MenPlus_locator);
        obj.click(Tshirt_locator);
        String actual_text = obj.getText(verify_menTshirt_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    
    public String ScrollUp(){
        obj.click(Arrow_locator);
        String actual_text = obj.getText(ScrollUp_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    
    public String ScrollUp2(){
        obj.scrollToElement(Home_locator);
        String actual_text = obj.getText(ScrollUp_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
}
