package product;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import config.ConfigReader;
import utils.WaitUtils;

public class CreateNewProductTest extends BaseTest{
	private CreateNewProduct createNewProduct;
	@BeforeClass
	public void initPages() {
		createNewProduct = new CreateNewProduct(DriverFactory.getDriver());
	}
	
	@Test(description = "create new product test here")
	public void testCreateNewProduct() {
		WaitUtils.getWait(DriverFactory.getDriver());
		String pname=ConfigReader.get("pname");
        String sku=ConfigReader.get("sku");
        String brand=ConfigReader.get("brand");
        String category=ConfigReader.get("category");
        String price=ConfigReader.get("price");
        String unit=ConfigReader.get("unit");
        String discount=ConfigReader.get("discount");
        String purchase=ConfigReader.get("purchase-price");
        String discount_amount=ConfigReader.get("discount-amount");
        String image_url=ConfigReader.get("image-url");
        String description=ConfigReader.get("description");
        String expire_date=ConfigReader.get("expire-date");
		createNewProduct.createProduct(pname,sku,brand,category,price,unit,discount,purchase,discount_amount,image_url,description,expire_date);
		System.out.println("CreateNewProduct : True");
	}
}
