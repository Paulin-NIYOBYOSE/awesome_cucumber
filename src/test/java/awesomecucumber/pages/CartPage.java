package awesomecucumber.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    @FindBy(css = "td[class='product-name'] a") private WebElement productNameFld;
    @FindBy(css = "input[type='number']") private WebElement quantityFld;
    @FindBy(css = ".cart-empty") private WebElement emptyCartMsg;
    @FindBy(css = "button[name = 'update_cart']") private WebElement updateCartBtn;
    @FindBy(css = ".woocommerce-message") private WebElement updateMsg;

    public CartPage(WebDriver driver) { super(driver); }

    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOf(productNameFld)).getText();
    }
    public int getProductQuantity() {
        return Integer.parseInt(wait.until(ExpectedConditions.visibilityOf(quantityFld)).getAttribute("value"));
    }
    public static void removeProduct(String productName){
        By removeBtn = By.cssSelector("a.remove[aria-label='Remove this item']");
        wait.until(ExpectedConditions.elementToBeClickable(removeBtn)).click();
    }
    public String getEmptyCartMessage(){
        return wait.until(ExpectedConditions.visibilityOf(emptyCartMsg)).getText();
    }
    public void updateQuantity(int quantity){
        WebElement qty = wait.until(ExpectedConditions.visibilityOf(quantityFld));
        qty.clear();
        qty.sendKeys(String.valueOf(quantity));
        wait.until(ExpectedConditions.elementToBeClickable(updateCartBtn)).click();
        wait.until(ExpectedConditions.visibilityOf(updateMsg));
    }
}