package Task2_RESTAPI;
import java.io.*;
import java.net.*;

public class RestApiClient {
    public static void main(String[] args) {
        try {
            String apiUrl = "https://api.open-meteo.com/v1/forecast?latitude=13.0827&longitude=80.2707&current_weather=true";
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) response.append(line);

            String result = response.toString();
            System.out.println("Raw API Response: " + result);

            // Find "current_weather" block only
            String currentWeather = result.split("\"current_weather\":")[1];
            
            // Extract temperature value
            String tempValue = currentWeather.split("\"temperature\":")[1].split(",")[0]
                                .replaceAll("[^0-9.\\-]", ""); // keep only numbers
            double temp = Double.parseDouble(tempValue);

            // Extract windspeed value
            String windValue = currentWeather.split("\"windspeed\":")[1].split(",")[0]
                                .replaceAll("[^0-9.\\-]", "");
            double wind = Double.parseDouble(windValue);

            System.out.println("🌦 Current Weather in Chennai:");
            System.out.println("Temperature: " + temp + " °C");
            System.out.println("Windspeed: " + wind + " km/h");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
