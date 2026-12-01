package awesomecucumber.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.Map;

public class CheckoutPage extends BasePage {
    @FindBy(id = "billing_first_name") private WebElement firstNameFld;
    @FindBy(id = "billing_last_name") private WebElement lastNameFld;
    @FindBy(id = "billing_address_1") private WebElement addressFld;
    @FindBy(id = "billing_city") private WebElement cityFld;
    @FindBy(id = "billing_postcode") private WebElement zipFld;
    @FindBy(id = "billing_email") private WebElement emailFld;
    @FindBy(id = "select2-billing_state-container") private WebElement stateDropDown;
    @FindBy(id = "select2-billing_country-container") private WebElement countryDropDown;
    @FindBy(id = "place_order") private WebElement placeOrderBtn;
    @FindBy(css = ".woocommerce-notice") private WebElement noticeTxt;
    @FindBy(css = ".woocommerce-shipping-totals .amount") private WebElement shippingAmt;
    private final By overlay = By.cssSelector(".blockUI.blockOverlay");

    public CheckoutPage(WebDriver driver) { super(driver); }

    private void type(WebElement field, String value) {
        WebElement e = wait.until(ExpectedConditions.visibilityOf(field));
        e.clear();
        e.sendKeys(value);
    }

    private void pickFromDropDown(WebElement dropDown, String text) {
        wait.until(ExpectedConditions.elementToBeClickable(dropDown)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[text()='" + text + "']"))).click();
    }

    public void setBillingDetails(Map<String, String> d) {
        type(firstNameFld, d.get("firstname"));
        type(lastNameFld, d.get("lastname"));
        type(addressFld, d.get("address_line1"));
        type(cityFld, d.get("city"));
        pickFromDropDown(stateDropDown, d.get("state"));
        type(zipFld, d.get("zip"));
        type(emailFld, d.get("email"));
    }

    public void selectCountry(String country) {
        pickFromDropDown(countryDropDown, country);
        waitForOverlaysToDisappear(overlay);   // totals refresh after a country change
    }

    public void placeOrder() {
        waitForOverlaysToDisappear(overlay);
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();
    }

    public String getNotice() { return wait.until(ExpectedConditions.visibilityOf(noticeTxt)).getText(); }
    public String getShippingCost() { return wait.until(ExpectedConditions.visibilityOf(shippingAmt)).getText(); }
}