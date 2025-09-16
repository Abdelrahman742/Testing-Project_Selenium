package Pages;
import My_Framework.seleniumFramework;
import org.openqa.selenium.By;


public class Information {
    seleniumFramework obj;
    private final By creared_locator=By.cssSelector("div.col-sm-9>h2>b");
    private final By info_radio_locator=By.cssSelector("div.radio-inline>label>div#uniform-id_gender1");
    private final By info_name_locator=By.cssSelector("div.form-group>input#name");
    private final By info_email_locator=By.cssSelector("div.form-group>input#email");
    private final By info_password_locator=By.cssSelector("div.form-group>input#password");
    private final By info_day_locator=By.cssSelector("select#days");
    private final By info_months_locator= By.cssSelector("select#months");
    private final By info_years_locator=By.cssSelector("select#years");
    private final By info_checkbox1_locator=By.cssSelector("input#newsletter");
    private final By info_checkbox2_locator=By.cssSelector("input#optin");
    private final By info_firstname_locator=By.id("first_name");
    private final By info_lastname_locator=By.id("last_name");
    private final By info_company_locator=By.id("company");
    private final By info_address1_locator=By.id("address1");
    private final By info_address2_locator=By.id("address2");
    private final By info_country_locator=By.cssSelector("select#country");
    private final By info_state_locator=By.id("state");
    private final By info_city_locator=By.id("city");
    private final By info_zipcode_locator=By.id("zipcode");
    private final By info_mobile_number_locator=By.id("mobile_number");
    private final By info_button_locator =By.cssSelector("form>button[data-qa='create-account']");
    
    public Information(seleniumFramework obj) {
        this.obj=obj;
    }
    
    public String fillInfo(){
        obj.selectRadioButton(info_radio_locator);
        obj.sendKeys(info_name_locator, "abdo");
        obj.sendKeys(info_email_locator, "abdelrah@gmail.com");
        obj.sendKeys(info_password_locator, "Bb982003#");
        obj.selectDropdownByIndex(info_day_locator, 2);
        obj.selectDropdownByIndex(info_months_locator, 2);
        obj.selectDropdownByIndex(info_years_locator, 2);
        obj.checkCheckbox(info_checkbox1_locator);
        obj.checkCheckbox(info_checkbox2_locator);
        obj.sendKeys(info_firstname_locator, "abdo");
        obj.sendKeys(info_lastname_locator, "ibra");
        obj.sendKeys(info_company_locator, "ain");
        obj.sendKeys(info_address1_locator, "st");
        obj.sendKeys(info_address2_locator, "sem");
        obj.selectDropdownByVisibleText(info_country_locator, "India");
        obj.sendKeys(info_state_locator, "te");
        obj.sendKeys(info_city_locator, "ca");
        obj.sendKeys(info_zipcode_locator, "89");
        obj.sendKeys(info_mobile_number_locator, "3");
        obj.click(info_button_locator);
        String actual_text = obj.getText(creared_locator);
        System.out.println("actual text is "+actual_text);
        
        return actual_text;
    }
}
