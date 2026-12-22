package OOP;

// Parent class
class Teacher {
    String schoolName = "Sunrise Public School";

    void markAttendance() {
        System.out.println("Marking attendance..");
    }

    void teachStudents() {
        System.out.println("Teaching students..");
    }
}

// Child class inheriting from Teacher
class SportsCoach extends Teacher {
    String sport = "Football";

    void conductPractice() {
        System.out.println("Coach is conducting " + sport + " practice");
    }

    void showDetails() {
        System.out.println("Coach Details...");
        System.out.println("Coach School: " + schoolName);
        System.out.println("Coach Sport: " + sport);
    }
}

class SchoolApp {
    public static void main(String[] args) {
        SportsCoach c = new SportsCoach();
        c.markAttendance();
        c.teachStudents();
        c.conductPractice();
        c.showDetails();
    }
}