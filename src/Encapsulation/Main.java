package Encapsulation;

import static Encapsulation.User.isUserLiveCity;

public class Main {

    static void main(String[] args) {

        User user1 = new User();
        user1.setName("Ramin");
        user1.setSurname("Elizade");
        user1.setAge(28);

        System.out.println(user1.getName());
        isUserLiveCity = "Baku";



        Student student = new Student();
        student.name = "Mehemmed";

        user1.student = student;
        System.out.println("Student name: " + user1.student.name  );

    }





}
