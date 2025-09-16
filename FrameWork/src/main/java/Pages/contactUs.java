package Pages;
import My_Framework.seleniumFramework;
import org.openqa.selenium.By;

public class contactUs {
    seleniumFramework obj;
    private final By contact_Page_locator = By.cssSelector("div.contact-form>h2");
    private final By contact_name_locator = By.cssSelector("input[name='name']");
    private final By contact_email_locator = By.cssSelector("input[name='email']");
    private final By contact_subject_locator = By.cssSelector("input[name='subject']");
    private final By contact_message_locator = By.cssSelector("textarea[name='message']");
    private final By contact_upload_locator = By.cssSelector("input[name='upload_file']");
    private final By contact_button_locator = By.cssSelector("input[type='submit']");
    private final By contact_status_locator = By.cssSelector("div.status");
    private final By contact_home_button_locator = By.cssSelector("div#form-section>a");
    private final By Contact_locator = By.cssSelector("div.shop-menu>ul>li:nth-of-type(8)>a");
    private final By home_verify = By.cssSelector("div.shop-menu>ul>li:nth-of-type(1)>a");
    
    public contactUs(seleniumFramework obj) {
        this.obj=obj;
    }
    
    public String GoContact(){
        obj.click(Contact_locator);
        String actual_text = obj.getText(contact_Page_locator);
        System.out.println("actual text is "+contact_Page_locator);
        return actual_text;
    }
    public String Enter_data(){
        obj.sendKeys(contact_name_locator, "abdo");
        obj.sendKeys(contact_email_locator, "a@m.com");
        obj.sendKeys(contact_subject_locator, "bvhah");
        obj.sendKeys(contact_message_locator, "bcba");
        //obj.sendKeys(contact_upload_locator,"F:\\text.txt");
        obj.click(contact_button_locator);
        obj.acceptAlert();
        String actual_text = obj.getText(contact_status_locator);
        System.out.println("actual text is "+contact_status_locator);
        return actual_text;
    }
    public String BackToHome(){
        obj.click(contact_home_button_locator);
        String actual_text = obj.getText(home_verify);
        System.out.println("actual text is "+home_verify);
        return actual_text;
    }
}
