package awesomecucumber.stepdefinitions;

import awesomecucumber.context.TestContext;
import awesomecucumber.pages.*;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;
import java.math.BigDecimal;

public class CheckoutStepDefinitions {
    private final TestContext context;
    private final StorePage storePage;
    private final CheckoutPage checkoutPage;

    public CheckoutStepDefinitions(TestContext context) {
        this.context = context;
        storePage = new StorePage(context.driver);
        checkoutPage = new CheckoutPage(context.driver);
    }

    @Given("I'm a guest customer")
    public void iMAGuestCustomer() { storePage.load("/store"); }

    @And("my billing details are")
    public void myBillingDetailsAre(DataTable table) { context.billing = table.asMaps().get(0); }

    @And("I'm on the Checkout page")
    public void iMOnTheCheckoutPage() { checkoutPage.load("/checkout"); }

    @When("I provide billing details")
    public void iProvideBillingDetails() { checkoutPage.setBillingDetails(context.billing); }

    @And("I place an order")
    public void iPlaceAnOrder() { checkoutPage.placeOrder(); }

    @Then("the order should be placed successfully")
    public void theOrderShouldBePlacedSuccessfully() {
        Assert.assertEquals(checkoutPage.getNotice(), "Thank you. Your order has been received.");
    }

    @When("I select the billing country {string}")
    public void iSelectTheBillingCountry(String country) { checkoutPage.selectCountry(country); }

    @Then("the shipping cost should be {bigdecimal}")
    public void theShippingCostShouldBe(BigDecimal expected) {
        BigDecimal actual = new BigDecimal(checkoutPage.getShippingCost().replace("$", "").replace(",", ""));
        Assert.assertEquals(actual.compareTo(expected), 0);
    }
}