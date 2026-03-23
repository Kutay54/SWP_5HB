package observerMatura;

public class Main {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        Display appAnzeige = new Display("App-Anzeige");
        Display webAnzeige = new Display("Web-Dashboard");

        station.addObserver(appAnzeige);
        station.addObserver(webAnzeige);

        station.setMeasurements(22.5f, 60.0f);
    }
}