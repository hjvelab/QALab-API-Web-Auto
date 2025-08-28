package com.nttdata.page;

import org.openqa.selenium.By;

public class CategoryPage {

    public static By category(String varCategory)
    {
        return By.xpath("//div[@id='_desktop_top_menu']//li[contains(@class,'category')]/a[contains(normalize-space(.),'" + varCategory + "')]");
    }

    public static By subCategory(String varSubCategory)
    {
        return By.xpath("//div[@class='block-categories']//ul[@class='category-sub-menu']//a[contains(normalize-space(.),'" + varSubCategory + "')]");
    }

}
