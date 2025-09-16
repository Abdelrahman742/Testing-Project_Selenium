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

public class searchProduct {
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
    public void searchProduct_testCase()
    {   
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        actual_text = p8.GoProducts();
        assertEquals(actual_text,"ALL PRODUCTS","you are not in products page");//products page
        
        actual_text = p8.searchProduct();
        assertEquals(actual_text,"SEARCHED PRODUCTS","you are not in products page");//products page
    }
    @Test
    public void searchProductPlusAdd_testCase()
    {   
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        actual_text = p8.GoProducts();
        assertEquals(actual_text,"ALL PRODUCTS","you are not in products page");//products page
        
        actual_text = p8.searchProduct();
        assertEquals(actual_text,"SEARCHED PRODUCTS","you are not in products page");//products page
        
        actual_text = p8.verify_searchProduct();
        assertEquals(actual_text,"Men Tshirt","you are not in products page");//products page
        
        actual_text = p8.addToCartAfterSearch();
        assertEquals(actual_text,"Men Tshirt","you are not in products page");//products page
        
        p9.GoCart();
        
        actual_text = p5.GoSignUp();
        assertEquals(actual_text,"New User Signup!","you are not in login/sign-up page");//signUp page
        
        actual_text = p5.fillLogin();
        assertEquals(actual_text,"Logged in as kd","you are not in home page");//login
        
        p9.GoCart();
        
        actual_text = p8.verify_AfterLogin();
        assertEquals(actual_text,"Men Tshirt","it is not product name");
    }
}
