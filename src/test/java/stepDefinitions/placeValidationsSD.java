package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.Assert;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;
import java.io.IOException;

import static io.restassured.RestAssured.given;

public class placeValidationsSD extends Utils {

    RequestSpecification requestSpec;
    ResponseSpecification responseSpec;
    Response response;
    TestDataBuild payloads = new TestDataBuild();

    @Given("Add place payload with {string} {string} {string}")
    public void add_place_payload_with(String name, String language, String address) throws IOException {
        RestAssured.useRelaxedHTTPSValidation();
        //Given Add place payload - CODE
        requestSpec = given().spec(requestSpecification()).body(payloads.addPlacePayload(name, language, address));
    }
    @When("user calls {string} using {string} http request")
    public void user_calls_using_http_request(String resource, String method) {
        APIResources apiResource =  APIResources.valueOf(resource);
        System.out.println(apiResource.getResource());
        if(method.equalsIgnoreCase("POST"))
            response = requestSpec.when().post(apiResource.getResource());
        else if(method.equalsIgnoreCase("GET"))
            response = requestSpec.when().get(apiResource.getResource());
    }
    @Then("the API call got success with status code {int}")
    public void the_api_call_got_success_with_status_code(int statusCode) {
        Assert.assertEquals(statusCode, response.getStatusCode());
    }
    @Then("{string} in response body is {string}")
    public void in_response_body_is(String key, String value) {
        Assert.assertEquals(value, getResponseValue(response, key));
    }

    @Then("verify place_id created maps with {string} using {string}")
    public void verify_place_id_created_maps_with_using(String expectedName, String resource) throws IOException {
        String place_id = getResponseValue(response, "place_id");
        requestSpec = given().spec(requestSpecification()).queryParam("place_id",place_id);
        user_calls_using_http_request(resource, "GET");
        String actualName = getResponseValue(response, "name");
        Assert.assertEquals(expectedName, actualName);
    }
}
