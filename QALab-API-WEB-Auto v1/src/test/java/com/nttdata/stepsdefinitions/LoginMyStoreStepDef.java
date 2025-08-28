package com.nttdata.stepsdefinitions;

import com.nttdata.steps.CategorySteps;
import com.nttdata.steps.LoginSteps;
import com.nttdata.steps.ProductSteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class LoginMyStoreStepDef {
    private WebDriver webDriver;

    private CategorySteps inventorySteps(WebDriver driver){
        return new CategorySteps(driver);
    }

    private ProductSteps productSteps(WebDriver driver){
        return new ProductSteps(driver);
    }


    @Dado("que me encuentro en la página de la tienda My Store")
    public void queMeEncuentroEnLaPáginaDeLaTiendaMyStore() {
        webDriver = getDriver();
        webDriver.get("https://qalab.bensg.com/store/pe");
        webDriver.findElement(By.cssSelector("span.hidden-sm-down")).click();
        screenShot();
    }

    @Y("inicio sesión con las credenciales emeal: {string} y contraseña: {string}")
    public void inicioSesiónConLasCredencialesEmealYContraseña(String emeal, String password) {
        LoginSteps loginSteps = new LoginSteps(webDriver);
        loginSteps.typeUser(emeal);
        loginSteps.typePassword(password);
        loginSteps.login();
        screenShot();
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String category, String subCategory) {
        inventorySteps(webDriver).getCategory(category);
        inventorySteps(webDriver).getSubCategory(subCategory);
    }

    @Y("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int cantidad) {

        productSteps(webDriver).clickFirstProduct();

    }

    @Entonces("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
    }

    @Y("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
    }

    @Cuando("finalizo la compra")
    public void finalizoLaCompra() {
    }

    @Entonces("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
    }

    @Y("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
    }
}
