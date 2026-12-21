package APIAutomation.TestCases;

import APIAutomation.Utils.commons;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC01_HeadRequest {
    String token;

    commons com = new commons();

    @BeforeMethod
    public void preCondition(){
        token = com.generateBearerToken();
    }

    @Test
    public void tc01(){
        RestAssured.baseURI = "https://theqaguy007s-api.onrender.com";
        RequestSpecification spec = RestAssured.given();
        spec.header("Authorization","Bearer "+token);
        Response response = spec.head("/items");
        Assertions.assertThat(response.getStatusCode())
                .isEqualTo(200);
//        System.out.println(response.asPrettyString());
//        System.out.println(response.headers());
        System.out.println(response.getHeader("Server"));
    }


}
