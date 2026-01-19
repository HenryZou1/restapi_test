package com.fdmgroup.restapitesting;

import org.junit.jupiter.api.Test;

import com.fdmgroup.model.product;

import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;
public class ApiTest {
	
	//@Test
	public void getCatergoried() {
		String url = "http://localhost:80/api_testing/product/read.php";
		ValidatableResponse request =given().when().get(url).then();
		request.log().body();
	}
	
	@Test
	public void getProduct() {
		String url = "http://localhost:80/api_testing/product/read.php";
		ValidatableResponse request = given().queryParam("id" , 2).when().get(url).then().assertThat().statusCode(200);
		
	}

	//@Test
	public void createProduct() {
		String url = "http://localhost:80/api_testing/product/create.php";
		String body = "{"
				+ "\"name\":\"Water Bottle\", "
				+ "\"description\": \" blue waterbottle\","
				+ "\"price\" : 12,"
				+ "\"category_id\": 3 }";
	
		ValidatableResponse request = given().body(body).when().post(url).then();
		request.log().body();
	}
	
	//@Test
	public void updateProduct(){
		String endpoint =  "http://localhost:80/api_testing/product/update.php";
		String body = "{"
				+ "\"id\":\"1000\", "
				+ "\"name\":\"Water Bottle\", "
				+ "\"description\": \" blue waterbottle\","
				+ "\"price\" : 15,"
				+ "\"category_id\": 3 }";
		ValidatableResponse request = given().body(body).when().post(endpoint).then();
		request.log().body();
	}
	
	//@Test
	public void createSerializedProduct() {
		String url = "http://localhost:80/api_testing/product/create.php";
		product body = new product("Water Bottle", "Blue water bottle", 12, 3);
	
		ValidatableResponse request = given().body(body).when().post(url).then();
		request.log().body();
	}
	
	//@Test
	public void create() {
		String Url = "http://localhost:80/api_testing/product/create.php";
		product body = new product ("Sweatband", "Sweatband",5,3);
		ValidatableResponse request = given().body(body).when().post(Url).then();
		request.log().body();
	}
	//@Test
	public void update() {
	
		String Url = "http://localhost:80/api_testing/product/update.php";
		product body = new product ("Sweatband", "Sweatband",5,3);
		ValidatableResponse request = given().body(body).when().post(Url).then();
		request.log().body();
	}
}
