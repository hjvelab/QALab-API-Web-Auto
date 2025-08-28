package com.nttdata.steps;

import com.nttdata.page.CategoryPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CategorySteps {

    private WebDriver driver;

    //contrsuctor
    public CategorySteps(WebDriver driver){
        this.driver = driver;
    }

    public void getCategory(String category){
        driver.findElement(CategoryPage.category(category)).click();
    }

    public void getSubCategory(String subCategory){
        driver.findElement(CategoryPage.subCategory(subCategory)).click();
    }





}
