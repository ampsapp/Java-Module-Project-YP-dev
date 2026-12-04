import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Race race = new Race();

        for(int i = 1; i <=3; i++) {

            //ввод названия машины. цикл будет работать пока название пустое
            String name = "";
            while(name.isEmpty()) {
                System.out.println("— Введите название машины №" + i + ":");
                //name = scanner.next();
                name = scanner.nextLine().trim(); // использую nextLine , чтобы можно вводить длинные названия через пробел, например, Лада Калина.
            }

            // ввод скорости с проверкой на int и диапазон скорости
            int speed = getValidSpeed(scanner, i);
            Car car = new Car (name, speed); // создаем объект машины с введенными данными
            race.updateLeader(car.getName(), car.getSpeed()); // перезаписываем машину с лучшей скоростью
        }

        System.out.println("Самая быстрая машина: " + race.getLeaderName());
        scanner.close();
    }

    private static int getValidSpeed(Scanner scanner, int carNumber) {
        while (true){
            System.out.println("— Введите скорость машины №" + carNumber + ":");

            if (scanner.hasNextInt()){
                int speed = scanner.nextInt();
                scanner.nextLine(); // убираем энтер после ввода числа, чтобы не задваивать ввод следущего названия машины
                if (speed >= 0 && speed <= 250) {
                    return speed; //возвращаем верную скорость
                } else {
                    System.out.println("— Неправильная скорость");
                }
            } else {
                System.out.println("— Неправильная скорость");
                scanner.next(); // убираем неправильный ввод из бесконечной проверки и переходим к следующему
            }
        }
    }
}