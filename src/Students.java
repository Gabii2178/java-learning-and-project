class Studente {
    String name;
    static int totalStudents = 0;

    Studente(String name) {
        this.name = name;
        totalStudents++;
    }

    static void showTotal() {
        System.out.println("Total Students: " + totalStudents);
    }
}

public class Students {
    public static void main(String[] args) {
        new Studente ("Amina");
        new Studente ("Brice");
        new Studente ("Nico");
        new Studente ("Titoe");
        Studente.showTotal();
    }
}
