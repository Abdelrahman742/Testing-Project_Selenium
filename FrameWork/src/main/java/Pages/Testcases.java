package Pages;
import My_Framework.seleniumFramework;
import org.openqa.selenium.By;

public class Testcases {
    seleniumFramework obj;
    private final By testCases_locator = By.cssSelector("div.shop-menu>ul>li:nth-of-type(5)>a");
    private final By testCases_verify=By.cssSelector("h2.title>b");
    
    public Testcases(seleniumFramework obj) {
        this.obj=obj;
    }
    
    public String GoTestCases(){
        obj.click(testCases_locator);
        String actual_text = obj.getText(testCases_verify);
        System.out.println("actual text is "+testCases_verify);
        return actual_text;
    }
}
