package Pages;
import My_Framework.seleniumFramework;
import org.openqa.selenium.By;

public class signUp {
    seleniumFramework obj;
    private final By infoPage_loactor =By.cssSelector("div.login-form>h2>b");
    private final By signUp_locator = By.cssSelector("div.shop-menu>ul>li:nth-of-type(4)>a");
    private final By signUpPage_locator = By.cssSelector("div.signup-form>h2");
    private final By signUp_Name_locator = By.name("name");
    private final By signUp_Email_locator= By.cssSelector("div.signup-form > form > input[placeholder='Email Address']");
    private final By signUp_Button_locator =By.cssSelector("div.signup-form>form>button");
    private final By login_Email_locator= By.cssSelector("div.login-form > form > input[placeholder='Email Address']");
    private final By login_password_locator= By.cssSelector("div.login-form > form > input[placeholder='Password']");
    private final By login_Button_locator =By.cssSelector("div.login-form>form>button");
    private final By login_verify_locator =By.cssSelector("div.shop-menu>ul>li:nth-of-type(10)>a");
    private final By login_incorrect_locator=By.cssSelector("div.login-form > form > p");
    private final By register_exiting_locator= By.cssSelector("div.signup-form > form > p");
    
    public signUp(seleniumFramework obj) {
        this.obj=obj;
    }
    public String GoSignUp(){
        obj.click(signUp_locator);
        String actual_text = obj.getText(signUpPage_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String fillSignUp(){
        obj.sendKeys(signUp_Name_locator, "kd");
        obj.sendKeys(signUp_Email_locator, "as@gmoombnj.com");
        obj.click(signUp_Button_locator);
        String actual_text = obj.getText(infoPage_loactor);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String fillLogin(){
        obj.sendKeys(login_Email_locator, "as@gmoom.com");
        obj.sendKeys(login_password_locator, "123456");
        obj.click(login_Button_locator);
        String actual_text = obj.getText(login_verify_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String incorrectCheck(){
        obj.sendKeys(login_Email_locator, "as@gm.com");
        obj.sendKeys(login_password_locator, "Bb982003#");
        obj.click(login_Button_locator);
        String actual_text = obj.getText(login_incorrect_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String Register_existing_account(){
        obj.sendKeys(signUp_Name_locator, "abdo");
        obj.sendKeys(signUp_Email_locator, "as@gm.com");
        obj.click(signUp_Button_locator);
        String actual_text = obj.getText(register_exiting_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
}
