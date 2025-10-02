public class Temperature {
    public static void main(String[] args) {
        double temperature = 12;
        double fahrenheit = (temperature * 9 / 5) + 32;
        double celsius = (temperature - 32) * 5 / 9;
        double kelvin = temperature + 273.2;
        System.out.println("Температура в Фаренгейтах: " + fahrenheit);
        System.out.println("Температура в цельсиях: " + (celsius-celsius/1000));
        System.out.println("Температура в кельвинах: " + kelvin);
    }

}
