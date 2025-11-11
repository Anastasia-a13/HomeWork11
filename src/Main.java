import java.time.LocalDate;

public class Main {
    public static void isLeapYear(int year) {
        if (year > 1584 && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) {
            System.out.println(year + " год является високосным");
        } else if (year > 1584) {
            System.out.println(year + " год не является високосным");
        } else {
            System.out.println("Год должен быть больше, чем 1584, в котором был введен високосный год");
        }
    }

    public static void checkAppVersion(int clientOS, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();
        if (clientOS == 0 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для IOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientOS == 0) {
            System.out.println("Установите версию приложения для IOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Приложение недоступно для данной Операционной системы");
        }
    }

    public static int calculateDeliveryTime(int deliveryDistance) {
        if (deliveryDistance <= 0) {
            return -1;
        } else if (deliveryDistance < 20) {
            return 1;
        } else if (deliveryDistance < 60) {
            return 2;
        } else if (deliveryDistance < 100) {
            return 3;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {
        System.out.println("Задача №1");
        isLeapYear(2021);
        System.out.println("Задача  №2");
        checkAppVersion(0, 2025);
        System.out.println("Задача №3");
        int deliveryTime = calculateDeliveryTime(95);
        if (deliveryTime == -1) {
            System.out.println("Адрес вне зоны доставки, приносим свои извинения");
        } else {
            System.out.println("Для доставки карты потребуется дней: " + deliveryTime);
        }
    }
}