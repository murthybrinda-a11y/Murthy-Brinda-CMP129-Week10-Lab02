public class AnimalTest
{
    public static void main (String[] args)
    {
        Dog dog1 = new Dog("Lilly",4,"German Shepard");
        Dog dog2= new Dog("Coco",8,"Yorkie");
        Cat cat1= new Cat("mia",7,"Maine Coon");
        Cat cat2= new Cat("Luna",2,"Siamese");


        dog1.displayInfo();
        dog1.displayType();
        dog1.makeSound();


        System.out.println();


        dog2.displayInfo();
        dog2.displayType();
        dog2.makeSound();
        System.out.println();


        cat1.displayInfo();
        cat1.displayType();
        cat1.makeSound();
        System.out.println();


        cat2.displayInfo();
        cat2.displayType();
        cat2.makeSound();
        System.out.println();


        System.out.println("Updating "+dog1.getName()+"'s age");
        dog1.setAge(4);


        System.out.println("Updated Animal Info");
        dog1.displayInfo();
        dog1.displayType();
        dog1.makeSound();




    }    
}


