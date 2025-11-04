
package com.example;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class Main {
    public static void main(String[] args){
        AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
        Student s=ctx.getBean(Student.class);
        s.display();
        ctx.close();
    }
}
