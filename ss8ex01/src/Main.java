public class Main {
    public static void main(String[] args) {
        Animals[] animalsArray = new Animals[2]; // mang de luu dong vat

        // tao doi tuong dog va cat
        Dog dog1 = new Dog("Buddy", 3, "Golden Retriever");
        Cat cat1 = new Cat("whiskers", 2, "Ghi");
        // them vao mang
        animalsArray[0] = dog1;
        animalsArray[1] = cat1;
        // hien thi thon tin va am thanh cua tung doi tuong
        for (Animals animal : animalsArray){
            animal.displayInfo();
            System.out.println("am thanh: " + animal.makeSound());
            System.out.println();
        }
    }
}