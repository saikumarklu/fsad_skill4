package klu.Spring_DI_Skill_4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        System.out.println("SKILL - 4 PROJECT!");

        ApplicationContext context =
                new AnnotationConfigApplicationContext(App_Config.class);

        Student s = context.getBean(Student.class);

        System.out.println(s);
    }
}
