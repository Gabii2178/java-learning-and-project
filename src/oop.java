class Dog{
    // declaring and initialising attributes
    String breed;
    int age;
    String color;

    // methods to set breed, age, color
    public void setBreed(String breed){
        this.breed = breed;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setColor(String color){
        this.color = color;
    }

    //method to print all three attributes
    public void printDetails(){
        System.out.print("Dog Details ...");
        System.out.print('\n');
        System.out.print(this.breed);
        System.out.print('\n');
        System.out.print(this.age);
        System.out.print('\n');
        System.out.print(this.color);
    }
}
public class oop {
    public static void main(String[] args){
        // creating object of class dog
        Dog obj = new Dog();

        //setting attributes
        obj.setBreed("Chiwawa ");
        obj.setAge(2);
        obj.setColor("Brownish Black");

        //printing values
        obj.printDetails();
    }
}
