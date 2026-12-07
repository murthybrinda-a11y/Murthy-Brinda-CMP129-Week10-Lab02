public class Cat extends Animal
{
    public Cat(String name, int age, String species)
    {
        super(name,age,species);
    }    
    @Override
    public void makeSound()
    {
        System.out.print("Sound: Meow!");
    }
    public void displayType()
    {
        System.out.println("Animal Type: Cat");
    }
}
