package Utilities;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class dataUtils {
    private static final String TEST_DATA_PATH = "src/test/resources/TestData/";

    public static String getJsonData(String fileName, String key) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File jsonFile = new File(TEST_DATA_PATH + fileName);
            JsonNode rootNode = mapper.readTree(jsonFile);
            return rootNode.get(key).asText();
        } catch (IOException e) {

            logUtils.error("The data is not found! Please check the file path and file name: " + e.getMessage());
            return null;
        } catch (NullPointerException e) {
            logUtils.error("The key you are looking for is not in the JSON file!");
            return null;
        }
    }

    public static String getPropertyValue(String fileName, String key) {
        Properties prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/" + fileName);
            prop.load(fis);
        } catch (IOException e) {

            logUtils.error("Failed to load property file: " + fileName + " -> " + e.getMessage());
        }
        return prop.getProperty(key);
    }
}