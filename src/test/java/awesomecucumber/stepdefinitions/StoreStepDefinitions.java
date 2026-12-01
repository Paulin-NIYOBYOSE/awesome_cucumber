package awesomecucumber.stepdefinitions;

import awesomecucumber.context.TestContext;
import awesomecucumber.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class StoreStepDefinitions {
    private final StorePage storePage;
    private final CartPage cartPage;

    public StoreStepDefinitions(TestContext context) {
        storePage = new StorePage(context.driver);
        cartPage = new CartPage(context.driver);
    }

    @Given("I'm on the Store Page")
    public void iMOnTheStorePage() { storePage.load("/store"); }

    @When("I add a {string} to the cart")
    public void iAddAToTheCart(String product) { storePage.addToCart(product); }

    @And("I have a {string} in the cart")
    public void iHaveAInTheCart(String product) {
        storePage.load("/store");
        storePage.addToCart(product);
    }

    @Then("I should see {int} {string} in the cart")
    public void iShouldSeeInTheCart(int quantity, String product) {
        Assert.assertEquals(cartPage.getProductName(), product);
        Assert.assertEquals(cartPage.getProductQuantity(), quantity);
    }
    @When ("I remove {string} from the cart")
    public void iRemoveFromTheCart(String product){
        CartPage.removeProduct(product);
    }
    @Then("The cart should be empty")
    public void theCartShoulBeEmpty(){
        Assert.assertEquals(cartPage.getEmptyCartMessage(),"Your cart is currently empty.");
    }

    @When("I change the quantity to {int}")
    public void i_change_quantity_to(int  quantity) {
        cartPage.updateQuantity(quantity);
    }
}