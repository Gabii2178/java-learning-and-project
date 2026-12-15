public class Student {
    String name;
    String matricule;
    String level;

    // constructors
    Student(String name, String matricule, String level){
        this.name = name;
        this.matricule = matricule;
        this.level = level;
    }

    void introduce(){
        System.out.println("Hi i am " + name + "("+ matricule + "), level " + level);
    }

    void moveToNextLevel(){
        System.out.println("");
    }
}
