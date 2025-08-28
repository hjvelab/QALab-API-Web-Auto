package com.nttdata.steps;

import com.nttdata.page.CategoryPage;
import com.nttdata.page.ProductPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    //contrsuctor
    public ProductSteps(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int getTotalProducts() {
        List<WebElement> products = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(ProductPage.totalProducts)
        );
        return products.size();
    }

    public void clickFirstProduct() {
        WebElement first = wait.until(
                ExpectedConditions.elementToBeClickable(ProductPage.primerProduct)
        );
        first.click();
    }


}
