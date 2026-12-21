package APIAutomation.TestCases;

import APIAutomation.Utils.commons;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.assertj.core.api.Assertions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.HashMap;

public class TC02_APIChaining {

    String token;
    String id;
    commons com = new commons();

    @BeforeTest
    public void preCondition(){
        token = com.generateBearerToken();
    }

    @Test
    public void tc02() throws Exception{
        RestAssured.baseURI = "https://theqaguy007s-api.onrender.com";
        RequestSpecification spec = RestAssured.given();
        spec.header("Authorization","Bearer "+token);
        spec.header("Content-Type","application/json");
//        HashMap<Object,Object> hm = new HashMap<>();
//        hm.put("name","Sample");
//        hm.put("quantity",5);
//        hm.put("price",1.25);
//        hm.put("category","Misc");
        spec.body(com.readTestData("TC02_APIChaining","name","quantity","price","category"));
        Response response = spec.post("/items");
        Assertions.assertThat(response.getStatusCode())
                .isEqualTo(201);
        System.out.println(response.asPrettyString());
        id=response.jsonPath().get("data.id").toString();
        Assertions.assertThat(id)
                        .isNotEmpty();
        Assertions.assertThat(response.jsonPath().get("message").toString())
                        .isEqualToIgnoringCase("Item Created");
        System.out.println(id);
    }

    @AfterMethod
    public void postCondition(){
        RestAssured.baseURI = "https://theqaguy007s-api.onrender.com";
        RequestSpecification spec = RestAssured.given();
        spec.header("Authorization","Bearer "+token);
        Response response = spec.pathParam("id",id)
                .get("/items/{id}");
        System.out.println(response.asPrettyString());
        Assertions.assertThat(response.getStatusCode())
                .isEqualTo(200);
    }
}
