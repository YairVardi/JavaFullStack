package Extensions;

import Utilities.CommonOps;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.json.simple.JSONObject;

public class apiActions extends CommonOps
{
    @Step ("Get Data From Server")
    public static Response get(String ParamValues)
    {
        response = httpRequest.get(ParamValues);
        System.out.println(response.prettyPrint());
        return response;
    }

    @Step ("Extract Value From Json Format")
    public static String extractFromJson(Response response,String path)
    {
        jp=response.jsonPath();
        return jp.get(path).toString();
    }

    @Step ("Post Data to Server")
    public static Response post(JSONObject params,String resource)
    {
        httpRequest.header("Content-Type","application/json");
        httpRequest.body(params.toJSONString());
        response = httpRequest.post(resource);
        System.out.println(response.prettyPrint());
        return response;
    }

    @Step ("Update Data to Server")
    public static Response put(JSONObject params,String resource)
    {
        httpRequest.header("Content-Type","application/json");
        httpRequest.body(params.toJSONString());
        response = httpRequest.put(resource);
        System.out.println(response.prettyPrint());
        return response;
    }

    @Step ("Delete Data to Server")
    public static Response delete(String resource)
    {
        response = httpRequest.delete(resource);
        System.out.println(response.prettyPrint());
        return response;
    }


}
