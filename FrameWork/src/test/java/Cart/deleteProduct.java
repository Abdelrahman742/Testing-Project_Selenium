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
import Pages.Products;

public class deleteProduct {
    seleniumFramework obj=new seleniumFramework();
    pageModel p1;
    Information p2;
    accountCreated p3;
    deletAccount p4;
    signUp p5;
    Cart p9;
    Products p8;
    
    @BeforeMethod
    public void goToDriver()
    {
        p1 = new pageModel(obj);
        p2 = new Information(obj);
        p3=new accountCreated(obj);
        p4 =new deletAccount(obj);
        p5=new signUp(obj);
        p9=new Cart(obj);
        p8 = new Products(obj);
        p1.intit();
    }
    @AfterMethod
    public void closeDriver()
    {
        p1.close();
    }
    @Test
    public void delete() throws InterruptedException{
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        p1.add_To_Cart_From_Home();
        
        p9.GoCart();
        
        actual_text = p9.deleteProducts();
        assertEquals(actual_text,"Done","you are not in home page");
    }
}
