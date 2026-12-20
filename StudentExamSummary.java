public class StudentExamSummary {
    public static void main(String[] args){
        int maths = 85;
        int science = 90;
        int english = 78;
        int count = 0;
        int totalMarks = maths + science + english;
        int averageMarks = totalMarks/3;
        String grade = (averageMarks>=80)?"Excellent" : "Good";
        count++;
        System.out.println("Total Marks : " + totalMarks);
        System.out.println("Average Marks : " + averageMarks);
        System.out.println("Grade : " + grade);
        System.out.println("Students Evaluated : " + count);
        
    
    }
}