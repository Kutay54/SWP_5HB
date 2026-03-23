package observerMatura;

public class Display implements Observer {
    private String name;

    public Display(String name) {
        this.name = name;
    }

    @Override
    public void update(float temperature, float humidity) {
        System.out.println(name + ": Temperatur = " + temperature
                + "°C, Luftfeuchtigkeit = " + humidity + "%");
    }
}