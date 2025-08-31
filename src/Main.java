import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println(permission(generateRandomAge(),20));
        System.out.println(permission(generateRandomAge(),35));
        System.out.println(permission(generateRandomAge(),10));
        System.out.println(permission(generateRandomAge(),5));
        System.out.println(permission(generateRandomAge(),-20));
    }

    public static int generateRandomAge() {
        Random rand = new Random();
        return rand.nextInt(15, 60);
    }

    public static String permission(int age, int temperature) {
        if (age >= 20 && age <= 45) {
            if (temperature >= -30 && temperature <= -20) {
                return ("Можно идти гулять, возраст: " + age + "температура: " + temperature + "градуса");
            } else if (temperature >= 0 && temperature <= 28) {
                return ("Можно идти гулять, возраст: : "  + age + " температура: " + temperature + " градуса ");
            }
        } else if (age > 45) {
            if (temperature >= -10 && temperature <= 25) {
                return ("Можно идти гулять, возраст: : " + age + "температура: " + temperature + " градуса");
            }
        }
        return "Оставайтесь дома";
    }
}