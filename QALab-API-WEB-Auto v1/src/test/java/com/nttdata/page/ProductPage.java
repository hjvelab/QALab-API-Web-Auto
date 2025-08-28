package com.nttdata.page;

import org.openqa.selenium.By;

public class ProductPage {

    public static By totalProducts = By.xpath("//div[@class='products row']//div[contains(@class,'js-product')]");

    public static By primerProduct = By.xpath("(//div[@class='products row']//div[contains(@class,'js-product')])[1]");



}
