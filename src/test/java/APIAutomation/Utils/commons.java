package APIAutomation.Utils;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.assertj.core.api.Assertions;

import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Properties;

public class commons {

    public String generateBearerToken(){
        RestAssured.baseURI = "https://theqaguy007s-api.onrender.com";
        RequestSpecification spec = RestAssured.given();
        Response response = spec.post("/auth/token");
        Assertions.assertThat(response.getStatusCode())
                .isEqualTo(201);
        System.out.println(response.asPrettyString());
        JsonPath json = response.jsonPath();
        return json.get("token");
    }

    public HashMap<Object,Object> readTestData(String fileName, String... params) throws Exception{
        String filePath = System.getProperty("user.dir")+"\\src\\test\\java\\APIAutomation\\TestData\\"+fileName+".properties";
        File file = new File(filePath);
        FileInputStream fis = new FileInputStream(file);
        Properties prop = new Properties();
        prop.load(fis);
        HashMap<Object,Object> hm = new HashMap<>();
        for(int i=0;i< params.length;i++){
            hm.put(params[i],prop.getProperty(params[i]));
        }
        return hm;
    }
}
