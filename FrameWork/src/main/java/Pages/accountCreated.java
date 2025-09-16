package Pages;
import My_Framework.seleniumFramework;
import org.openqa.selenium.By;

public class accountCreated {
    seleniumFramework obj;
    private final By created_button_locator=By.cssSelector("div.pull-right>a");
    private final By login_in_locator=By.cssSelector("div.shop-menu>ul>li:nth-of-type(10)>a");
    
    public accountCreated(seleniumFramework obj) {
        this.obj=obj;
    }
    
    public String confirmAccount(){
        obj.click(created_button_locator);
        String actual_text = obj.getText(login_in_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
}
