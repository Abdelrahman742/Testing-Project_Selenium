package Products;
import static org.testng.Assert.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.pageModel;
import Pages.Information;
import Pages.accountCreated;
import Pages.deletAccount;
import Pages.signUp;
import Pages.Products;
import Pages.Cart;
import My_Framework.seleniumFramework;

public class Recomended {
    seleniumFramework obj=new seleniumFramework();
    pageModel p1;
    Information p2;
    accountCreated p3;
    deletAccount p4;
    signUp p5;
    Products p8;
    Cart p9;
    
    @BeforeMethod
    public void goToDriver()
    {
        p1 = new pageModel(obj);
        p2 = new Information(obj);
        p3=new accountCreated(obj);
        p4 =new deletAccount(obj);
        p5=new signUp(obj);
        p8=new Products(obj);
        p9=new Cart(obj);
        p1.intit();
    }
    @AfterMethod
    public void closeDriver()
    {
        p1.close();
    }
    @Test
    public void recomendProduct_testcase(){
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        p8.addRecommend();
        
        p9.GoCart();
        
        actual_text = p8.verify_recomend();
        assertEquals(actual_text,"Blue Top","you are not in home page");//home page
    }
}
