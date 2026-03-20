package org.rest.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.rest.api.GetResponse;
import org.rest.api.applicationApi.WorkspaceApi;
import org.rest.pojo.MainBody;
import org.rest.utils.WorkspacePayloadBuilder;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.rest.api.Route.EXPIRED_TOKEN;

public class WorkspaceSteps {
    private Response response;
    private static String workspaceId;
    private MainBody requestBody;

    @Given("I have a valid workspace payload")
    public void i_have_valid_workspace_payload() {
        requestBody = WorkspacePayloadBuilder.buildWorkspace(
                "Temp Workspace",
                "personal",
                "This is a personal workspace",
                "This is about workspace"
        );
    }

    @When("I send POST request to create workspace")
    public void i_send_post_request() {
        response = WorkspaceApi.post(requestBody);
        workspaceId=GetResponse.getWorkspaceId(response);
    }

    @Then("the response status code should be {int}")
    public void validate_status_code(int statusCode) {
        assertThat(response.statusCode(), equalTo(statusCode));
    }

    @Then("workspace id should be generated")
    public void workspace_id_generated() {
        assertThat(workspaceId, matchesPattern("[a-z0-9-]{36}"));
    }

    @Then("workspace name should be {string}")
    public void workspace_name_should_be(String name) {
        assertThat(response.path("workspace.name").toString(), equalTo(name));
    }

    @Given("a workspace already exists")
    public void workspace_already_exists() {

    }

    @When("I send GET request for that workspace")
    public void get_workspace() {
        response = WorkspaceApi.getSingleWorkspace(workspaceId);
    }

    @Given("I have a valid workspace payload for PUT Request")
    public void i_have_valid_workspace_payload_for_put_req() {
        requestBody = WorkspacePayloadBuilder.buildWorkspace(
                "Modified Temp Workspace",
                "personal",
                "This is a personal workspace",
                "This is about workspace"
        );
    }

    @When("I send PUT request to create workspace")
    public void put_workspace() {
        response = WorkspaceApi.put(requestBody, workspaceId);
        workspaceId=GetResponse.getWorkspaceId(response);
    }

    @When("I delete the workspace")
    public void delete_workspace() {
        response = WorkspaceApi.delete(workspaceId);
    }

    @Then("workspace should not exist anymore")
    public void workspace_should_not_exist() {
        response = WorkspaceApi.getWorkspaceAfterDeleteCall(workspaceId);
        assertThat(response.statusCode(), equalTo(404));
    }

    @Then("error name should be {string}")
    public void error_name_should_be(String name){
        assertThat(response.path("error.name").toString(), equalTo(name));
    }

    @Then("error message should be {string}")
    public void error_message_should_be(String name){
        assertThat(response.path("error.message").toString(), equalTo(name));
    }

    @Given("I have a workspace payload without workspace name")
    public void i_have_workspace_payload_wihtout_name() {
        requestBody = WorkspacePayloadBuilder.buildWorkspace(
                "",
                "personal",
                "This is a personal workspace",
                "This is about workspace"
        );
    }

    @When("I create the workspace using json body with expired token")
    public void create_the_workspace_with_expired_token() {
        response = WorkspaceApi.post(EXPIRED_TOKEN,requestBody);
        JsonPath jp = new JsonPath(response.asString());
        workspaceId = jp.getString("workspace.id");
    }

}