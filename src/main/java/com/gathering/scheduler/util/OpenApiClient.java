package com.gathering.scheduler.util;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;

@Component
public class OpenApiClient {

    private final RestTemplate restTemplate;

    public OpenApiClient() {
        this.restTemplate = new RestTemplate();
    }

    public JSONArray fetchDataFromOpenApi(String url) throws ParseException, IOException {
        JSONParser parser = new JSONParser();
        JSONArray results = new JSONArray();
        String res = restTemplate.getForObject(url, String.class);
        JSONObject obj = (JSONObject) parser.parse(res);
        if (obj.get("result").toString().equals("success"))
            results = (JSONArray) obj.get("info");
        return results;
    }

}
