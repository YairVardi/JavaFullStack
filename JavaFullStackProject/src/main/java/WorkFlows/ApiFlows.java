package WorkFlows;

import Extensions.apiActions;
import Utilities.CommonOps;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public class ApiFlows extends CommonOps
{
    @Step ("Get Team From Grafana")
    public static String getTeamProperty(String jPath)
    {
        Response response= apiActions.get("/api/teams/search");
        return apiActions.extractFromJson(response,jPath);
    }

    @Step("Search Team In Grafana")
    public static String searchTeamProperty(String teamName, String jPath)
    {
        String encodedName;
        try {
            encodedName = URLEncoder.encode(teamName, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Failed to encode team name", e);
        }
        Response response = apiActions.get("/api/teams/search?query=" + encodedName);
        return apiActions.extractFromJson(response, jPath);
    }

    @Step ("Create New Team In Grafana")
    public static Response postTeam(String name,String email)
    {
        JSONObject params = new JSONObject();
        params.put("name", name);
        params.put("email", email);
        return apiActions.post(params,"/api/teams");
    }


    @Step ("update New Team In Grafana")
    public static Response updateTeam(String name,String email,String id)
    {
        JSONObject params = new JSONObject();
        params.put("name", name);
        params.put("email", email);
        return apiActions.put(params,"/api/teams/"+ id );
    }

    @Step ("delete New Team In Grafana")
    public static Response deleteTeam(String id)
    {
        return apiActions.delete("/api/teams/" + id);

}
}
