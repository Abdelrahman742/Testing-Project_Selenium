package Login_Package;
import static org.testng.Assert.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.pageModel;
import Pages.Information;
import Pages.accountCreated;
import Pages.deletAccount;
import Pages.signUp;
import My_Framework.seleniumFramework;

public class Log_delete_account {
    seleniumFramework obj=new seleniumFramework();
    pageModel p1;
    Information p2;
    accountCreated p3;
    deletAccount p4;
    signUp p5;
    
    @BeforeMethod
    public void goToDriver()
    {
        p1 = new pageModel(obj);
        p2 = new Information(obj);
        p3=new accountCreated(obj);
        p4 =new deletAccount(obj);
        p5=new signUp(obj);
        p1.intit();
    }
    @AfterMethod
    public void closeDriver()
    {
        p1.close();
    }
    @Test
    public void login_delete_testCase()
    {   
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page

        actual_text = p5.GoSignUp();
        assertEquals(actual_text,"New User Signup!","you are not in login/sign-up page");//login page
        
        actual_text = p5.fillSignUp();
        assertEquals(actual_text,"ENTER ACCOUNT INFORMATION","you are not in account information page");//info page
        
        actual_text=p2.fillInfo();
        assertEquals(actual_text,"ACCOUNT CREATED!","you are not in account created page");//info page
        
        actual_text = p3.confirmAccount();
        assertEquals(actual_text,"Logged in as abdoabdo","you are not in home page");//login page
        
        actual_text=p4.GoDeletPage();
        assertEquals(actual_text,"ACCOUNT DELETED!","you are not in account deleted page");//deleted page
        
        p4.confirmDeleted();
    }
    @Test
    public void Sub_Testcase(){
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        actual_text = p1.scrollToSubscribtion();
        assertEquals(actual_text,"SUBSCRIPTION","you are not Scroll rightly");//home page
        
        actual_text = p1.subcribe();
        assertEquals(actual_text,"You have been successfully subscribed!","you are not subcribe rightly");//home page
    }
}
