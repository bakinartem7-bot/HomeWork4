//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача №1");
        int clientOS = 1;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

        System.out.println("Задача №2");
        int clienDeviceYear = 2020;
        if (clientOS == 0 && clienDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 0 && clienDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clienDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientOS == 1 && clienDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

        System.out.println("Задача №3");
        int year = 1760;
        if (year > 1584) {
            if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
                System.out.println("год является високосным.");
            } else {
                System.out.println("Год не является високосным.");
            }
        } else if (year <= 1584) {
            System.out.println(" год должен быть больше 1584 года.");
        }
        System.out.println("Задача №4");
        int deliveryDistance = 95;
        int dayDelivery = 1;
        int distance20 = dayDelivery;
        int distance60 = dayDelivery + 1;
        int distance100 = dayDelivery + 2;
        if (deliveryDistance < 20) {
            System.out.println("Потребуется дней: " + distance20);
        } else if (deliveryDistance > 20 && deliveryDistance < 60) {
            System.out.println("Потребуется дней: " + distance60);
        } else if (deliveryDistance > 60 && deliveryDistance < 100) {
            System.out.println("Потребуется дней: " + distance100);
        } else {
            System.out.println("Вы находитесь дальше 100км, доставка не производится.");
        }
        System.out.println("Задача №5");
        int monthNumber = 12;
        switch (monthNumber) {
            case 1:
                System.out.println("Зима.");
                break;
            case 2:
                System.out.println("Зима.");
                break;
            case 3:
                System.out.println("Весна.");
                break;
            case 4:
                System.out.println("Весна.");
                break;
            case 5:
                System.out.println("Весна.");
                break;
            case 6:
                System.out.println("Лето.");
                break;
            case 7:
                System.out.println("Лето.");
                break;
            case 8:
                System.out.println("Лето.");
                break;
            case 9:
                System.out.println("Осень.");
                break;
            case 10:
                System.out.println("Осень.");
                break;
            case 11:
                System.out.println("Осень.");
                break;
            case 12:
                System.out.println("Зима.");
                break;
            default:
                System.out.println("нет такого месяца.");
        }

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

    }
}