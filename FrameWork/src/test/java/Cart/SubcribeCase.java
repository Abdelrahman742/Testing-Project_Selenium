package Cart;
import static org.testng.Assert.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.pageModel;
import Pages.Information;
import Pages.accountCreated;
import Pages.deletAccount;
import Pages.signUp;
import Pages.Cart;
import My_Framework.seleniumFramework;

public class SubcribeCase {
    seleniumFramework obj=new seleniumFramework();
    pageModel p1;
    Information p2;
    accountCreated p3;
    deletAccount p4;
    signUp p5;
    Cart p9;
    
    @BeforeMethod
    public void goToDriver()
    {
        p1 = new pageModel(obj);
        p2 = new Information(obj);
        p3=new accountCreated(obj);
        p4 =new deletAccount(obj);
        p5=new signUp(obj);
        p9=new Cart(obj);
        p1.intit();
    }
    @AfterMethod
    public void closeDriver()
    {
        p1.close();
    }
    @Test
    public void Sub_Testcase(){
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        p9.GoCart();
        
        actual_text = p1.scrollToSubscribtion();
        assertEquals(actual_text,"SUBSCRIPTION","you are not Scroll rightly");//home page
        
        actual_text = p1.subcribe();
        assertEquals(actual_text,"You have been successfully subscribed!","you are not subcribe rightly");//home page
    }
    @Test
    public void ScrollUp_Testcase(){
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        actual_text = p1.scrollToSubscribtion();
        assertEquals(actual_text,"SUBSCRIPTION","you are not Scroll rightly");//home page
        
        actual_text = p1.ScrollUp();
        assertEquals(actual_text,"Full-Fledged practice website for Automation Engineers","you are not Scroll rightly");//home page
    }
    @Test
    public void ScrollUp2_Testcase(){
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        actual_text = p1.scrollToSubscribtion();
        assertEquals(actual_text,"SUBSCRIPTION","you are not Scroll rightly");//home page
        
        actual_text = p1.ScrollUp2();
        assertEquals(actual_text,"Full-Fledged practice website for Automation Engineers","you are not Scroll rightly");//home page
    }
}
