package com.ecommerce.utilities;

import org.json.JSONArray;
import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonReader {

    private JSONObject jsonObject;

    public JsonReader(String path) {
        try {
            String content = new String(Files.readAllBytes(Paths.get(path)));
            jsonObject = new JSONObject(content);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public JSONArray getArray(String key) {
        return jsonObject.getJSONArray(key);
    }
}
