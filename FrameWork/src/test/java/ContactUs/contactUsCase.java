/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ContactUs;
import static org.testng.Assert.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.pageModel;
import Pages.Information;
import Pages.accountCreated;
import Pages.deletAccount;
import Pages.signUp;
import Pages.contactUs;
import My_Framework.seleniumFramework;

public class contactUsCase {
    seleniumFramework obj=new seleniumFramework();
    pageModel p1;
    Information p2;
    accountCreated p3;
    deletAccount p4;
    signUp p5;
    contactUs p6;
    
    @BeforeMethod
    public void goToDriver()
    {
        p1 = new pageModel(obj);
        p2 = new Information(obj);
        p3=new accountCreated(obj);
        p4 =new deletAccount(obj);
        p5=new signUp(obj);
        p6=new contactUs(obj);
        p1.intit();
    }
    @AfterMethod
    public void closeDriver()
    {
        p1.close();
    }
    @Test
    public void contactUS()
    {   
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        actual_text = p6.GoContact();
        assertEquals(actual_text,"GET IN TOUCH","you are not in contact page");//contact page
        
        actual_text = p6.Enter_data();
        assertEquals(actual_text,"Success! Your details have been submitted successfully.","you are not in success contact page");
        
        actual_text = p6.BackToHome();
        assertEquals(actual_text,"Home","you are not in home page");//home page
    }
}
