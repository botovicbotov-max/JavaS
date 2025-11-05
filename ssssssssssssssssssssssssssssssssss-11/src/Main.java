////import java.util.Scanner;
////import java.util.Random;
////
////public class Main {
////    public static void main(String[] args) {
////        Scanner scanner = new Scanner(System.in);
////        Random random = new Random();
////        int targetNumber = random.nextInt(100) + 1;
////        int guess = 0;
////
////        System.out.println("Я загадал число от 1 до 100. Попробуйте угадать!");
////
////        while (guess != targetNumber) {
////            System.out.print("Введите ваше число: ");
////            if (scanner.hasNextInt()) {
////                guess = scanner.nextInt();
////                if (guess < 0 || guess > 100) {
////                    System.out.println("Пожалуйста, введите число от 1 до 100.");
////                    continue;
////                }
////                if (guess < targetNumber) {
////                    System.out.println("Не верно:)! Мое число больше > твоего");
////                    System.out.print("Какое число я загадал?: ");
////                } else if (guess > targetNumber) {
////                    System.out.println("Не верно:)! Мое число меньше < твоего ");
////                    System.out.print("Какое число я загадал?: ");
////                } else {
////                    System.out.println("Урааа, ты угадал это число!: " + targetNumber);
////                }
////            } else {
////                System.out.println("Пожалуйста, введите корректное число.");
////                scanner.next();
////            }
////        }
////
////        scanner.close();
////    }
////}
////
////
//
//
//
//import java.util.Scanner;
//import java.util.Arrays;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
////        // Исходный массив случайных значений
////        int[] mas = {5, -3, 7, 3, -9, 8, 3, 5, 5, 6, 11, 17, -4, 15, 1};
////
////        // Выполнить сортировку элементов массива
////        Arrays.sort(mas);
////        System.out.println("Отсортированный массив: " + Arrays.toString(mas));
////
////        // Первые пять элементов скопируем в новый массив
////        int[] new_mas = new int[Math.min(5, mas.length)];
////        System.arraycopy(mas, 0, new_mas, 0, new_mas.length);
////        System.out.println("Первые 5 элементов нового массива: " + Arrays.toString(new_mas));
////
////        // Проверяем наличие элемента '5' среди первых пяти элементов
////        boolean foundFive = false;
////        for (int elem : new_mas) {
////            if (elem == 5) {
////                foundFive = true;
////                break;
////            }
////        }
////
////        // Итоговый массив из 10 элементов, заполненный либо 5, либо нулями
////        int[] result = new int[10];
////        if (foundFive) {
////            Arrays.fill(result, 5);
////        } else {
////            Arrays.fill(result, 0);
////        }
////        System.out.println("Итоговый массив: " + Arrays.toString(result));
////
////        // Второй исходный массив
////        int[] mas2 = {2, 4, 6, 7, 8, 9, 0, 2, 5, 34, 1, 5};
////
////        // Сравниваем первый новый массив (new_mas) с вторым массивом (mas2)
////        boolean equalsWithNewMas = Arrays.equals(new_mas, mas2);
////        System.out.println("Сравнение new_mas и mas2: " + equalsWithNewMas);
////
////        // Сравниваем исходный массив (mas) с новым массивом (mas2)
////        boolean equalsWithOriginalMas = Arrays.equals(mas, mas2);
////        System.out.println("Сравнение mas и mas2: " + equalsWithOriginalMas);
////
////        // Соединение двух массивов (если они разные):
////        if (!equalsWithOriginalMas && !equalsWithNewMas) {
////            int[] combinedArray = new int[mas.length + mas2.length];
////            System.arraycopy(mas, 0, combinedArray, 0, mas.length);
////            System.arraycopy(mas2, 0, combinedArray, mas.length, mas2.length);
////
////            System.out.println("Объединённый массив: " + Arrays.toString(combinedArray));
////        } else {
////            System.out.println("Массивы совпадают.");
////        }
//
//
////        int[] res1 = new int[3];
////        int[] res2 = new int[3];
////        int[] mas = {3,5,7,2,1,9};
////
////        int k = 0;
////
////        for (int i = 0; i<res1.length; i++ ) {
////            res1[k] = mas[i];
////            k++;
////        }
////
////        for (int i = 0; i<res2.length; i++ ) {
////            res2[i] = mas[i + res1.length];
////        }
////
////        System.out.println(Arrays.toString(res1));
////        System.out.println(Arrays.toString(res2));
//
////        int[] a1 = {1,2,3};
////        int[] a2 = {4,5,6};
////        int[] a3 = {7,8,9};
////
////        int[][] MyArray1 = {a1, a2, a3};
////        for(int i=0; i<3; i++) {
////
////            for (int j=0; j<3; j++) {
////                System.out.print(MyArray1[i][j]);
////                System.out.print(" ");
////            }
////            System.out.println();
////        }
////
////
////        int d=2;
////        int obr_s_diag_new = 0;
////        for (int t = 0; t<3; t++) {
////            for (int k=0; k<3; k++) {
////                if (k==t+d) {
////                    System.out.println(MyArray1[t][k]);
////
////                }
////            }
////        }
//
//        System.out.print("Добро пожаловать!");
//        System.out.print("");
//        int day = scanner.nextInt();
//
//
//        switch(day) {
//            case 1 -> System.out.println("");
//            case 2 -> System.out.println("");
//            case 3 -> System.out.println("");
//            case 4 -> System.out.println("");
//            case 5 -> System.out.println("");
//            case 6 -> System.out.println("");
//            case 7 -> System.out.println("");
//            default -> System.out.println("Неправильное число!");
//        }
//
//        scanner.close();
//    }
//}
//
//


//import java.util.Random;
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Random random = new Random();
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Добро пожаловать в игру Камень-Ножницы-Бумага!\nВыберите:");
//        System.out.println("1 - Камень\n2 - Ножницы\n3 - Бумага");
//
//        // Получаем выбор игрока
//        int playerChoice = scanner.nextInt();
//
//        // Генерируем случайный ход компьютера
//        int computerChoice = random.nextInt(3) + 1;
//
//        String result;
//        switch(playerChoice) {
//            case 1: // Камень
//                switch(computerChoice) {
//                    case 1:
//                        result = "Ничья!";
//                        break;
//                    case 2:
//                        result = "Победил игрок! Камень ломает ножницы.";
//                        break;
//                    case 3:
//                        result = "Победил компьютер! Бумага покрывает камень.";
//                        break;
//                    default:
//                        result = "Ошибка!";
//                }
//                break;
//
//            case 2: // Ножницы
//                switch(computerChoice) {
//                    case 1:
//                        result = "Победил компьютер! Камень ломает ножницы.";
//                        break;
//                    case 2:
//                        result = "Ничья!";
//                        break;
//                    case 3:
//                        result = "Победил игрок! Ножницы режут бумагу.";
//                        break;
//                    default:
//                        result = "Ошибка!";
//                }
//                break;
//
//            case 3: // Бумага
//                switch(computerChoice) {
//                    case 1:
//                        result = "Победил игрок! Бумага покрывает камень.";
//                        break;
//                    case 2:
//                        result = "Победил компьютер! Ножницы режут бумагу.";
//                        break;
//                    case 3:
//                        result = "Ничья!";
//                        break;
//                    default:
//                        result = "Ошибка!";
//                }
//                break;
//
//            default:
//                result = "Неправильный выбор. Попробуйте снова.";
//        }
//
//        System.out.println(result);
//        scanner.close();
//    }
//}

//import Cat.Cats;
//import Dog.Dogs;
//
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        Dogs obj_dogs = new Dogs();
////        Cats obj_cats = new Cats();
////        obj_cats.name = "Кнопа";
////        obj_cats.weight = 3.0;
////        obj_cats.color_body = "Бело-серый окрас";
////        obj_cats.breed = "Домашняя";
////        obj_cats.color_eyes = "Красивые";
////        obj_cats.male = "Женский";
////        obj_cats.age = 2;
////        obj_cats.tail_lenght = 12.0;
////        obj_cats.wool = new String[]{"Длинношерстная"};
////
////        System.out.println("★ ★ ★ ★ ★ ★ ★ ★ ★ ★ ★ ★ ★ ★ ★");
////        System.out.printf("\nМоя %s кошка %s!\n\n",
////                obj_cats.male.equals("Женский") ? "красивая" : "обворожительный",
////                obj_cats.name);
////        System.out.printf("Она украшена прекрасным %s окрасом, гармонично сочетающимся с глазами %s.\n",
////                obj_cats.color_body, obj_cats.color_eyes);
////        System.out.printf("%s весит всего %.1f кг, демонстрируя свою изящность и грациозность.\n",
////                obj_cats.name, obj_cats.weight);
////        System.out.printf("Её шерстка %s и мягкая на ощупь, создавая ощущение особого комфорта и радости каждый раз, когда мы гладим её.\n",
////                obj_cats.wool[0]);
////        System.out.printf("Хвостик длиной %.1f см часто играет роль индикатора настроения: радостно изгибаясь, он отражает счастье и удовлетворение жизнью.\n",
////                obj_cats.tail_lenght);
////        System.out.printf("Возраст %d года делает её умнее и мудрее, ведь каждое мгновение рядом с ней наполняется радостью и теплом.\n\n",
////                obj_cats.age);
//////        System.out.println("★ ★ ★ ★ ★ ★ ★ ★ ★ ★ ★ ★ ★ ★ ★");
////        obj_dogs.name = "Зорро";
////        obj_dogs.color_body = "Черный";
////        obj_dogs.wool = new String[]{"Короткошерстная"};
////
////        System.out.printf("%s имеет великолепный %s окрас тела, подчеркивающий силу и мощь бойцовой собаки.\n",
////                obj_dogs.name, obj_dogs.color_body);
////        System.out.printf("Его шерсть %s, плотная и блестящая, идеально подходит для активной жизни полных приключений и побед.\n",
////                obj_dogs.wool[0]);
////        System.out.println("Также моя собака умеет считать числа: ");
////        System.out.print("Введите первое число = ");
////        int u = scanner.nextInt();
////        System.out.print("Введите второе число = ");
////        int n = scanner.nextInt();
////        int res = obj_dogs.dog_sumator(u,n);
////        System.out.printf("Вот результат = %d\n", res);
////
////        System.out.println("Введите число и собака скажет, четное оно или нет");
////        System.out.print("Введите число = ");
////        int j = scanner.nextInt();
////
////        boolean isEvenResult = obj_dogs.isEven(j);
//
//
//
//        Figur rect = new Figur(10, 10);
//        double rectArea = rect.pl();
//        System.out.println("Площадь прямоугольника: " + rectArea);
//
//        // Ввод сторон треугольника
//        System.out.print("Введите сторону a: ");
//        double a = scanner.nextDouble();
//
//        System.out.print("Введите сторону b: ");
//        double b = scanner.nextDouble();
//
//        System.out.print("Введите сторону c: ");
//        double c = scanner.nextDouble();
//
//        // Вычисляем площадь треугольника по формуле Герона
//        double area = figur.heronArea(a, b, c);
//        System.out.println("Площадь треугольника: " + area);
//
////        obj_dogs.sound_bay_bay();
//        scanner.close();
//    }
//
//
//
//}

//import java.util.Scanner;
//import Figurs.Figur;
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        Figur rect = new Figur(10, 10);
//        double rectArea = rect.pl();
//        System.out.println("Площадь прямоугольника: " + rectArea);
//
//        System.out.print("Введите сторону a: ");
//        double a = scanner.nextDouble();
//
//        System.out.print("Введите сторону b: ");
//        double b = scanner.nextDouble();
//
//        System.out.print("Введите сторону c: ");
//        double c = scanner.nextDouble();
//
//        double area = Figur.heronArea(a, b, c);
//        System.out.println("Площадь треугольника: " + area);
//
//        scanner.close();
//    }
//}

import Examle.Exam;
import Figurs.Figur;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//        int choice;
//        boolean running = true;
//        String login = "",
//                password = "";
//
//        while (running) {
//            System.out.println("1. Установить логин и пароль");
//            System.out.println("2. Показать логин и пароль");
//            System.out.println("0. Выход");
//            choice = in.nextInt();
//
//            switch (choice) {
//                case 1:
//                    System.out.print("Введите логин: ");
//                    login = in.next();
//
//                    System.out.print("Введите пароль: ");
//                    password = in.next();
//
//                    System.out.println("Данные сохранены");
//                    break;
//
//                case 2:
//                    if (!login.isEmpty()) {
//                        System.out.println("Ваш логин: " + login);
//                        System.out.println("Ваш пароль: " + password);
//                    } else {
//                        System.out.println("Нет данных.");
//                    }
//                    break;
//
//                case 0:
//                    running = false;
//                    break;
//
//                default:
//                    System.out.println("Ошиюбка");
//                    break;
//            }
//        }

        System.out.print("Введите площадь: ");
        double area = in.nextDouble();

        Exam circle = new Exam();
        circle.set(area);

        double radius = circle.Radius();
        double diameter = 2 * radius;

        System.out.println("Диаметр круга: " + diameter);

        in.close();
    }
}