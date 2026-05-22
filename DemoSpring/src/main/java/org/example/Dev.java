package org.example;

public class Dev {

    private int age;
    private Computer com;

    public Dev(){
        System.out.println("Dev constructor");
    }

//    public Dev(int age) {
//        this.age = age;
//        System.out.println("Dev 1 constructor");
//    }

//    public Dev(Laptop laptop) {
//        this.laptop = laptop;
//        System.out.println("Dev 2 constructor");
//    }

//    public Laptop getLaptop() {
//        return laptop;
//    }

//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }


    public void setCom(Computer com) {
        this.com = com;
    }

   public Computer getCom(){
        return com;
   }

    //    public int getAge() {
//        return age;
//    }
//    public void setAge(int age) {
//        this.age = age;
//    }
    public void build(){
        System.out.println("Working on Awasome Project!");
        com.compile();
    }
}
