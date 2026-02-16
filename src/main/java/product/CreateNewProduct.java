package product;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import base.BasePage;
public class CreateNewProduct extends BasePage{
	Select select;
	public CreateNewProduct(WebDriver driver) {
		super(driver);
	}
	@FindBy(name="name")private WebElement name;
	@FindBy(name="sku")private WebElement sku;
	@FindBy(id="select2-brand_id-we-container")private WebElement dropdown_brand;
	@FindBy(id="select2-category_id-82-container")private WebElement dropdown_category;
	@FindBy(name="price")private WebElement price;
	@FindBy(name="unit_id")private WebElement dropdown_unit;
	@FindBy(name="discount_type")private WebElement dropdown_discount;
	@FindBy(name="purchase_price")private WebElement purchase_price;
	@FindBy(name="discount")private WebElement discount;
	@FindBy(id="thumbPreviewContainer")private WebElement profile;
	@FindBy(name="description")private WebElement description;
	@FindBy(name = "expire_date")private WebElement expiry_date;
	@FindBy(xpath = "//label[normalize-space()='Active']")private WebElement check_active;
	@FindBy(xpath = "//button[normalize-space()='Create']")private WebElement create_button;
	public void createProduct(String n, String s, String b, String c, String p, String u, String d, String pp, String da, String imgpath, String desc, String ed) {
		name.clear();
		sku.clear();
		price.clear();
		purchase_price.clear();
		discount.clear();
		description.clear();
		name.sendKeys(n);
		sku.sendKeys(s);
		select=new Select(dropdown_brand);
		select.selectByVisibleText(b);	
		select=new Select(dropdown_category);
		select.selectByVisibleText(c);
		price.sendKeys(p);
		select=new Select(dropdown_unit);
		select.selectByVisibleText(u);
		select=new Select(dropdown_discount);
		select.selectByVisibleText(d);
		purchase_price.sendKeys(pp);
		discount.sendKeys(da);
		profile.sendKeys(imgpath);
		description.sendKeys(desc);
		expiry_date.sendKeys(ed);
		check_active.click();
		create_button.submit();
	}
}
