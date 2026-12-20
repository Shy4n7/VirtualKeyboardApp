public class Main {    public static void main(String[] args) {
        int maths = 85;
        int science = 90;
        int english = 78;
        int totalMarks = maths + science + english;
        int averageMarks = totalMarks/3;
        String grade = (averageMarks>=80)?"Excellent" : "Good";
        System.out.println("Grade : " + grade);
    }
}
