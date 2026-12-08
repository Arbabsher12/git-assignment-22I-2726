public class Student {
    String name;
    int rollNo;
    int[] marks;

    Student(String name, int rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    double average() {
        int sum = 0;
        for (int m : marks) sum += m;
        return (double) sum / marks.length;
    }
    char grade() {
        double avg = average();
<<<<<<< HEAD
        if (avg >= 90) return 'A';
=======
        if (avg >= 85) return 'A';
>>>>>>> feature-grading
        else if (avg >= 70) return 'B';
        else if (avg >= 60) return 'C';
        else return 'F';
    }
}