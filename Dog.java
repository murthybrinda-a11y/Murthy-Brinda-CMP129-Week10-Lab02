public class Dog extends Animal
{
    public Dog(String name, int age, String species)
    {
        super(name,age,species);
    }
    @Override
    public void makeSound()
    {
        System.out.println("Sound: Woof!");
    }
    public void displayType()
    {
        System.out.println("Animal type: Dog");
    }
}
