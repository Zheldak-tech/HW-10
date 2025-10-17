package kz.kaznu.kirill;

public class Worker {
    final String name;
    final int age;

    public Worker(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    @Override
    public String toString(){
        return "Сотрудник " + name + ", возрастом " + age;
    }
}