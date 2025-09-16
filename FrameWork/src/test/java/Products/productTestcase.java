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

public class productTestcase {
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
    public void ViewProduct_testCase()
    {   
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        actual_text = p8.GoProducts();
        assertEquals(actual_text,"ALL PRODUCTS","you are not in products page");//products page
        
        actual_text = p8.productPage();
        assertEquals(actual_text,"Add to cart","you are not in product page");//product page
        
        actual_text = p8.productName();
        assertEquals(actual_text,"Blue Top","it is not product name");
        
        actual_text = p8.productCategorey();
        assertEquals(actual_text,"Category: Women > Tops","it is not product Categorey");
        
        actual_text = p8.productPrice();
        assertEquals(actual_text,"Rs. 500","it is not product Price");
        
        actual_text = p8.productAvalibility();
        assertEquals(actual_text,"Availability: In Stock","it is not product Avaliability");
        
        actual_text = p8.productCondition();
        assertEquals(actual_text,"Condition: New","it is not product Condition");
        
        actual_text = p8.productBrand();
        assertEquals(actual_text,"Brand: Polo","it is not product Brand");
    }
}
