package Pages;
import My_Framework.seleniumFramework;
import org.openqa.selenium.By;

public class Products {
    seleniumFramework obj;
    private final By Products_locator = By.cssSelector("div.shop-menu>ul>li:nth-of-type(2)>a");
    private final By Products_page_locator=By.cssSelector("div.features_items>h2");
    private final By firstProduct_locator=By.cssSelector("div.choose>ul>li>a[href='/product_details/1']");
    private final By firstProduct_page_locator=By.cssSelector("div.product-information>span>button");
    private final By productName_locator=By.cssSelector("div.product-information>h2");
    private final By productCateg_locator=By.cssSelector("div.product-information>p:nth-of-type(1)");
    private final By productPrice_locator=By.cssSelector("div.product-information>span>span");
    private final By productAva_locator=By.cssSelector("div.product-information>p:nth-of-type(2)");
    private final By productCond_locator=By.cssSelector("div.product-information>p:nth-of-type(3)");
    private final By productBrand_locator=By.cssSelector("div.product-information>p:nth-of-type(4)");
    private final By search_locator=By.cssSelector("input#search_product");
    private final By search_button_locator=By.cssSelector("button#submit_search");
    private final By search_verify_locator=By.cssSelector("h2.title");
    private final By add_product1_locator=By.cssSelector(".overlay-content>a[data-product-id='1']");
    private final By hovar_product1_locator=By.cssSelector(".col-sm-4>.product-image-wrapper>.single-products>.productinfo>a[data-product-id='1']");
    private final By hovar_product2_locator=By.cssSelector(".col-sm-4>.product-image-wrapper>.single-products>.productinfo>a[data-product-id='2']");
    private final By add_product2_locator=By.cssSelector(".overlay-content>a[data-product-id='2']");
    private final By add_products_button_locator = By.cssSelector("button.close-modal");
    private final By viewCart_locator = By.cssSelector("p>a[href='/view_cart'");
    private final By verify_product1 = By.cssSelector("a[href='/product_details/1']");
    private final By verify_product2 = By.cssSelector("a[href='/product_details/2']");
    private final By price_of_product1_locator =By.cssSelector("tr#product-1>td.cart_price>p");
    private final By quantity_of_product1_locator =By.cssSelector("tr#product-1>td.cart_quantity>button");
    private final By totalPrice_of_product1_locator =By.cssSelector("tr#product-1>td.cart_total>p");
    private final By price_of_product2_locator =By.cssSelector("tr#product-2>td.cart_price>p");
    private final By quantity_of_product2_locator =By.cssSelector("tr#product-2>td.cart_quantity>button");
    private final By totalPrice_of_product2_locator =By.cssSelector("tr#product-2>td.cart_total>p");
    private final By addQuantity_locator =By.cssSelector("input[name='quantity']");
    private final By addToCart_locator =By.cssSelector("span>button");
    private final By viewCart_forProduct_locator =By.cssSelector("a[href='/view_cart']");
    private final By verifyQuantity_locator =By.cssSelector("td.cart_quantity>button");
    private final By brands_locator =By.cssSelector("div.brands_products>h2");
    private final By Polo_locator =By.cssSelector("a[href='/brand_products/Polo']");
    private final By verifyPolo_locator =By.cssSelector("h2.title");
    private final By H_M_locator =By.cssSelector("a[href='/brand_products/H&M']");
    private final By verify_H_M_locator =By.cssSelector("h2.title");
    private final By verify_search_locator =By.cssSelector(".productinfo >p");
    private final By addFromSearch_locator =By.cssSelector(".productinfo>a[data-product-id='2']");
    private final By viewCartFromSearch_locator =By.cssSelector("p>a[href='/view_cart']");
    private final By verify_addFromSearch_locator =By.cssSelector("h4>a[href='/product_details/2']");
    private final By verify_writeReview_locator =By.cssSelector("a[href='#reviews']");
    private final By Review_Name_locator =By.cssSelector("input#name");
    private final By Review_email_locator =By.cssSelector("input#email");
    private final By Review_textarea_locator =By.cssSelector("textarea#review");
    private final By Review_button_locator =By.cssSelector("button#button-review");
    private final By verify_review_locator =By.cssSelector(".alert>span");
    private final By add_Recommend_locator =By.cssSelector("div#recommended-item-carousel>div.carousel-inner>div.item>.col-sm-4>.product-image-wrapper>.single-products>.productinfo>a[data-product-id='1']");
    private final By Continue_Recommend_locator =By.cssSelector(".modal-footer>button");
    
    
    public Products(seleniumFramework obj) {
        this.obj=obj;
    }
    
    public String GoProducts(){
        obj.click(Products_locator);
        String actual_text = obj.getText(Products_page_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String productPage(){
        obj.click(firstProduct_locator);
        String actual_text = obj.getText(firstProduct_page_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String productName(){
        String actual_text = obj.getText(productName_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String productCategorey(){
        String actual_text = obj.getText(productCateg_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String productPrice(){
        String actual_text = obj.getText(productPrice_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String productAvalibility(){
        String actual_text = obj.getText(productAva_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String productCondition(){
        String actual_text = obj.getText(productCond_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String productBrand(){
        String actual_text = obj.getText(productBrand_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String searchProduct(){
        obj.sendKeys(search_locator, "Men Tshirt");
        obj.click(search_button_locator);
        String actual_text = obj.getText(search_verify_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String addToCart1(){
        obj.moveToElement(hovar_product1_locator);
        obj.click(add_product1_locator);
        obj.click(add_products_button_locator);
        obj.moveToElement(hovar_product2_locator);
        obj.click(add_product2_locator);
        obj.click(viewCart_locator);
        String actual_text = obj.getText(verify_product1);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String addToCartAfterSearch(){
        obj.click(addFromSearch_locator);
        obj.click(viewCartFromSearch_locator);
        String actual_text = obj.getText(verify_addFromSearch_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String addToCart2(){
        String actual_text = obj.getText(verify_product2);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String addToCart_verifyP1(){
        String actual_text = "Failed";
        String actual_text1 = obj.getText(price_of_product1_locator);
        System.out.println("price 1 is done");
        String numberOnly = actual_text1.replaceAll("[^0-9]", "");
        System.out.println(numberOnly);
        System.out.println("price 1 convert is done");
        int price = Integer.parseInt(numberOnly);
        System.out.println(price);
        System.out.println("price 1 convert is done");
        String actual_text2 = obj.getText(quantity_of_product1_locator);
        int quantity = Integer.parseInt(actual_text2);
        String actual_text3 = obj.getText(totalPrice_of_product1_locator);
        String numberOnly2 = actual_text3.replaceAll("[^0-9]", "");
        int totalPrice = Integer.parseInt(numberOnly2);
        if(totalPrice == (price*quantity)){
            actual_text ="Done";
        }
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String addToCart_verifyP2(){
        String actual_text = "Failed";
        String actual_text1 = obj.getText(price_of_product2_locator);
        String numberOnly = actual_text1.replaceAll("[^0-9]", "");
        int price = Integer.parseInt(numberOnly);
        String actual_text2 = obj.getText(quantity_of_product2_locator);
        int quantity = Integer.parseInt(actual_text2);
        String actual_text3 = obj.getText(totalPrice_of_product2_locator);
        String numberOnly2 = actual_text3.replaceAll("[^0-9]", "");
        int totalPrice = Integer.parseInt(numberOnly2);
        if(totalPrice == (price*quantity)){
            actual_text ="Done";
        }
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String addMoreProduct(){
        for(int i=0;i<3;i++){
            obj.ArrowUp(addQuantity_locator);
        }
        obj.moveToElement(addToCart_locator);
        obj.click(addToCart_locator);
        obj.click(viewCart_forProduct_locator);
        obj.refreshPage();
        String actual_text = obj.getText(verifyQuantity_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String verify_Brands(){
        obj.moveToElement(brands_locator);
        String actual_text = obj.getText(brands_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String verify_Polo(){
        obj.click(Polo_locator);
        String actual_text = obj.getText(verifyPolo_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String verify_H_M(){
        obj.click(H_M_locator);
        String actual_text = obj.getText(verify_H_M_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String verify_searchProduct(){
        String actual_text = obj.getText(verify_search_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String verify_AfterLogin(){
        String actual_text = obj.getText(verify_product2);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String verify_recomend(){
        String actual_text = obj.getText(verify_product1);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String verifyReview(){
        String actual_text = obj.getText(verify_writeReview_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public String makeReview(){
        obj.sendKeys(Review_Name_locator, "abdo");
        obj.sendKeys(Review_email_locator, "as@gm.com");
        obj.sendKeys(Review_textarea_locator, "review");
        obj.click(Review_button_locator);
        String actual_text = obj.getText(verify_review_locator);
        System.out.println("actual text is "+actual_text);
        return actual_text;
    }
    public void addRecommend(){
        obj.scrollToElement(add_Recommend_locator);
        obj.click(add_Recommend_locator);
        obj.click(Continue_Recommend_locator);
    }
}

