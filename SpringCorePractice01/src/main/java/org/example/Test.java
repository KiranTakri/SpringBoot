package org.example;

public class Test {
    private Course course;

    public Test() {

    }

    public Test(Course course) {
        this.course = course;
    }
    //    public void setCourse(Course course) {
//        this.course = course;
//    }

    public void study(){
        int std=course.enroll();
        if(std>0){
            System.out.println("You can start your journey");
        }else{
            System.out.println("Payment failed....");
        }
    }
}
