package org.rest.api;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetResponse {

    public static JsonPath jp;
    public static String workspaceId;

    public static String getWorkspaceId(Response response){
        jp = new JsonPath(response.asString());
        workspaceId = jp.getString("workspace.id");
        return workspaceId;
    }
}