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
import Pages.Products;
import My_Framework.seleniumFramework;

public class Verify_Quantity {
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
    public void addMoreProducts_Testcase(){
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        actual_text = p1.viewProduct();
        assertEquals(actual_text,"Blue Top","you are not in home page");//home page
        
        actual_text = p8.addMoreProduct();
        assertEquals(actual_text,"4","it is wrong quantity");//home page
    }
    @Test
    public void makeOrder(){
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page
        
        p1.add_To_Cart_From_Home();
        
        p9.GoCart();
        
        p9.VerifyCart();
        //assertEquals(actual_text,"Item","you are not in cart page");
        
        p9.checkOut();
        
        actual_text = p5.fillSignUp();
        assertEquals(actual_text,"ENTER ACCOUNT INFORMATION","you are not in account information page");//info page
        
        actual_text=p2.fillInfo();
        assertEquals(actual_text,"ACCOUNT CREATED!","you are not in account created page");//info page
        
        actual_text = p3.confirmAccount();
        assertEquals(actual_text,"Logged in as abdoabdo","you are not in home page");//login page
        
        p9.GoCart();
        
        actual_text = p9.Verify_CheckOut();
        assertEquals(actual_text,"Done","it is not place order page");//login page
        
        actual_text = p9.finalCheckOut();
        assertEquals(actual_text,"ORDER PLACED!","it is not place order page");//login page
        
        p9.confirmedOrder();
        
        actual_text=p4.GoDeletPage();
        assertEquals(actual_text,"ACCOUNT DELETED!","you are not in account deleted page");//deleted page
        
        p4.confirmDeleted();
    }
    @Test
    public void makeOrder_First_signUP(){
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
        
        p1.add_To_Cart_From_Home();
        
        p9.GoCart();
        
        actual_text = p9.Verify_CheckOut();
        assertEquals(actual_text,"Done","it is not place order page");//login page
        
        actual_text = p9.finalCheckOut();
        assertEquals(actual_text,"ORDER PLACED!","it is not place order page");//login page
        
        p9.confirmedOrder();
        
        actual_text=p4.GoDeletPage();
        assertEquals(actual_text,"ACCOUNT DELETED!","you are not in account deleted page");//deleted page
        
        p4.confirmDeleted();
    }
    @Test
    public void makeOrder_First_logIn(){
        String actual_text = p1.GoHomePage();
        assertEquals(actual_text,"Home","you are not in home page");//home page

        actual_text = p5.GoSignUp();
        assertEquals(actual_text,"New User Signup!","you are not in login/sign-up page");//login page
        
        actual_text = p5.fillLogin();
        assertEquals(actual_text,"Logged in as abdo","you are not in home page");//login
        
        p1.add_To_Cart_From_Home();
        
        p9.GoCart();
        
        actual_text = p9.Verify_CheckOut();
        assertEquals(actual_text,"Done","it is not place order page");//login page
        
        actual_text = p9.finalCheckOut();
        assertEquals(actual_text,"ORDER PLACED!","it is not place order page");//login page
        
        p9.confirmedOrder();
        
        actual_text=p4.GoDeletPage();
        assertEquals(actual_text,"ACCOUNT DELETED!","you are not in account deleted page");//deleted page
        
        p4.confirmDeleted();
    }
}
