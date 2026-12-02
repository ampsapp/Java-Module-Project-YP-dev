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
            int speed = 0;
            while (true){
                System.out.println("— Введите скорость машины №" + i + ":");

                if (scanner.hasNextInt()){
                    speed = scanner.nextInt();
                    scanner.nextLine(); // убираем энтер после ввода числа, чтобы не задваивать ввод следущего названия машины
                    if (speed < 0 || speed > 250) {
                        System.out.println("— Неправильная скорость");
                    } else {
                        break;
                    }
                } else {
                    System.out.println("— Неправильная скорость");
                    scanner.next(); // убираем неправильный ввод из бесконечной проверки и переходим к следующему
                }
            }

            Car car = new Car (name, speed); // создаем объект машины с введенными данными
            race.updateLeader(car.name, car.speed); // перезаписываем машину с лучшей скоростью
        }

        System.out.println("Самая быстрая машина: " + race.leaderName);
        scanner.close();

    }
}