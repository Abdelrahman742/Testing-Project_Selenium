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
import My_Framework.seleniumFramework;

public class makeReview {
    seleniumFramework obj=new seleniumFramework();
    pageModel p1;
    Information p2;
    accountCreated p3;
    deletAccount p4;
    signUp p5;
    Products p8;
    
    @BeforeMethod
    public void goToDriver()
    {
        p1 = new pageModel(obj);
        p2 = new Information(obj);
        p3=new accountCreated(obj);
        p4 =new deletAccount(obj);
        p5=new signUp(obj);
        p8=new Products(obj);
        
        p1.intit();
    }
    @AfterMethod
    public void closeDriver()
    {
        p1.close();
    }
    
    @Test
    public void Review_testCase()
    {   
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        actual_text = p8.GoProducts();
        assertEquals(actual_text,"ALL PRODUCTS","you are not in products page");//products page
        
        actual_text = p8.productPage();
        assertEquals(actual_text,"Add to cart","you are not in product page");//product page
        
        actual_text = p8.verifyReview();
        assertEquals(actual_text,"WRITE YOUR REVIEW","you are not in product page");//product page
        
        actual_text = p8.makeReview();
        assertEquals(actual_text,"Thank you for your review.","you are not in product page");//product page
    }
}
