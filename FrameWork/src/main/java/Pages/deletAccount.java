package Pages;
import My_Framework.seleniumFramework;
import org.openqa.selenium.By;

public class deletAccount {
    seleniumFramework obj;
    private final By deleted_locator=By.cssSelector("div.shop-menu>ul>li:nth-of-type(5)>a");
    private final By deletedPage_locator=By.cssSelector("div.col-sm-9>h2>b");
    private final By deletedPage_button_locator=By.cssSelector("div.pull-right>a");
    private final By logoutPage_locator = By.cssSelector("div.shop-menu>ul>li:nth-of-type(4)>a");
    private final By logout_verify_locator = By.cssSelector("div.login-form>h2");
    
    public deletAccount(seleniumFramework obj) {
        this.obj=obj;
    }
    
    public String GoDeletPage(){
        obj.click(deleted_locator);
        String actual_text = obj.getText(deletedPage_locator);
        System.out.println("actual text is "+actual_text);
        
        return actual_text;
    }
    public void confirmDeleted(){
        obj.click(deletedPage_button_locator);
    }
    
    public String GoLogout(){
        obj.click(logoutPage_locator);
        String actual_text = obj.getText(logout_verify_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
}
