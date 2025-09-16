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

public class Category {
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
    public void CategoryProduct_testCase()
    {   
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        actual_text = p1.categoryProducts();
        assertEquals(actual_text,"Done","you are not in women category page");//home page
        
        actual_text = p1.categoryProductsMen();
        assertEquals(actual_text,"MEN - TSHIRTS PRODUCTS","you are not in men category page");//home page
    }
    @Test
    public void BrandProduct_testCase()
    {   
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        actual_text = p8.GoProducts();
        assertEquals(actual_text,"ALL PRODUCTS","you are not in producs page");//home page
        
        actual_text = p8.verify_Brands();
        assertEquals(actual_text,"BRANDS","it is not brands");//home page
        
        actual_text = p8.verify_Polo();
        assertEquals(actual_text,"BRAND - POLO PRODUCTS","it is not Polo brand");//home page
        
        actual_text = p8.verify_H_M();
        assertEquals(actual_text,"BRAND - H&M PRODUCTS","it is not H&M brand");//home page
    }
}
