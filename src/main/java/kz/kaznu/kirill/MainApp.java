package kz.kaznu.kirill;

import java.util.ArrayList;

import java.util.LinkedList;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        ArrayList<Integer> arraylist = addArray(7, 11);
        System.out.println(arraylist);
        List<Integer> numbers = List.of(34, 4, 85, 3, 9, 56);
        System.out.println(AddFiveMore(numbers));
        ArrayList<Integer> list3 = new ArrayList<>(List.of(1, 2, 3, 4));
        zamena(list3, 5);
        System.out.println(list3);
        List<Integer> list4 = new LinkedList<>();
        valueOn(list4, 6);
        List<Worker> workers = new ArrayList<>();
        workers.add(new Worker("Кирилл", 20));
        workers.add(new Worker("Мурат", 25));
        workers.add(new Worker("Нурсултан", 30));
        workers.add(new Worker("Абай", 35));
        System.out.println("Список имён: " + getWorkersName(workers));
        System.out.println("Старше нужного возраста: " + getWorkersAgeEquals(workers, 24));
        System.out.println("Больше ли средний возраст относительно среднего? - " + CheckArithMeans(workers, 25));
        System.out.println("Самый молодой сотрудник это: " + YoungMan(workers).toString());
    }

    public static ArrayList<Integer> addArray(int min, int max) {
        ArrayList<Integer> list1 = new ArrayList<>();
        for (int i = min; i <= max; i++) {
            list1.add(i);
        }
        return list1;
    }

    public static int AddFiveMore(List<Integer> list) {
        int sum = 0;
        for (int num : list) {
            if (num > 5) {
                sum += num;
            }
        }
        return sum;
    }

    public static void zamena(List<Integer> list, int n) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, n);
        }
    }

    public static void valueOn(List<Integer> list, int n) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, list.get(i) + n);
        }
    }

    public static List<String> getWorkersName(List<Worker> workers) {
        List<String> names = new ArrayList<>();
        for (Worker w : workers) {
            names.add(w.getName());

        }
        return names;
    }

    public static int getWorkersAgeEquals(List<Worker> workers, int min_age) {
        for (Worker w : workers) {
            if (w.age >= min_age) {
                return w.age;
            }
        }
        return min_age;
    }
    public static boolean CheckArithMeans(List<Worker> workers, int min_means){
        double s = 0;
        for (Worker w: workers){
            s += w.age;
        }
        double average = s / workers.size();
        return average > min_means;
    }
    public static Worker YoungMan(List<Worker> workers){
        Worker young = workers.get(0);
        for (Worker w: workers){
            if (w.getAge() < young.getAge()){
                young = w;
            }
        }
        return young;
    }
}