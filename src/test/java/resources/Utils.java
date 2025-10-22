package resources;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.*;
import java.util.Properties;

import static org.hamcrest.Matchers.equalTo;

public class Utils {
    public static RequestSpecification requestSpec;
    ResponseSpecification responseSpec;

    public RequestSpecification requestSpecification() throws IOException {
        if(requestSpec==null) {
            //add place base request specification
            PrintStream logs = new PrintStream(new FileOutputStream("logs.txt"));
            requestSpec = new RequestSpecBuilder().setBaseUri(getGlobalValue("baseUrl")).setContentType(ContentType.JSON).
                    addQueryParam("key", "qaclick123")
                    .addFilter(RequestLoggingFilter.logRequestTo(logs))
                    .addFilter(ResponseLoggingFilter.logResponseTo(logs)).build();
            return requestSpec;
        }
        return requestSpec;
    }

    public ResponseSpecification responseSpecification() {
        //add place response specification
        responseSpec = new ResponseSpecBuilder().
                expectStatusCode(200).expectContentType(ContentType.JSON)
                .expectBody("scope",equalTo("APP"))
                .expectHeader("Server","Apache/2.4.52 (Ubuntu)").build();
        return responseSpec;
    }

    public static String getGlobalValue(String key) throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/java/resources/global.properties");
        prop.load(fis);
        return prop.getProperty(key);
    }

    public String getResponseValue(Response response, String key){
        String addPlaceResponse = response.asString();
        JsonPath js = new JsonPath(addPlaceResponse);
        return js.get(key).toString();
    }
}
