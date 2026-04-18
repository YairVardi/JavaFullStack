package SanityTest;

import Extensions.verifications;
import Utilities.CommonOps;
import WorkFlows.ApiFlows;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(Utilities.Listeners.class)
public class GrafanaAPI extends CommonOps
{


  @Test(description = "Test01 - Add Team and Verify")
  @Description("Add Team to Grafana and Verify it")

   public void Test01_AddTeamandVerify()
  {
      String teamName = "Barca-" + System.currentTimeMillis();
      Response createResponse = ApiFlows.postTeam(teamName, "messi10@gmail.com");
      Assert.assertEquals(createResponse.statusCode(), 200);
      verifications.text(ApiFlows.searchTeamProperty(teamName, "teams[0].name"), teamName);
  }

    @Test(description = "Test02 - Update Team and Verify")
    @Description("Update Team to Grafana and Veirfy it")

    public void Test02_UpdateTeamandVerify()
    {
        String originalName = "Barca-" + System.currentTimeMillis();
        Response createResponse = ApiFlows.postTeam(originalName, "messi10@gmail.com");
        Assert.assertEquals(createResponse.statusCode(), 200);

        String teamId = createResponse.jsonPath().getString("teamId");
        String updatedName = originalName + "-updated";
        Response updateResponse = ApiFlows.updateTeam(updatedName, "messi10@gmail.com", teamId);
        Assert.assertEquals(updateResponse.statusCode(), 200);
        verifications.text(ApiFlows.searchTeamProperty(updatedName, "teams[0].name"), updatedName);
    }

    @Test(description = "Test03 - Delete Team and Verify")
    @Description("Delete Team to Grafana and Veirfy it")

    public void Test03_UpdateTeamandVerify()
    {
        String teamName = "Barca-" + System.currentTimeMillis();
        Response createResponse = ApiFlows.postTeam(teamName, "messi10@gmail.com");
        Assert.assertEquals(createResponse.statusCode(), 200);

        String teamId = createResponse.jsonPath().getString("teamId");
        Response deleteResponse = ApiFlows.deleteTeam(teamId);
        Assert.assertEquals(deleteResponse.statusCode(), 200);
        verifications.text(ApiFlows.searchTeamProperty(teamName, "totalCount"), "0");
    }
}

