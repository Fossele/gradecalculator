class GradeCalculator{
    String name;
    String studentId;
    int[] grades;

    public GradeCalculator( String name,String studentId,int[] grades){
        this.name = name;
        this.studentId = studentId;
        this.grades = grades;
    }
    
    public int getAverage(){
        int total = 0;
        int average = 0;
        for (int grade: this.grades){
            total += grade;
        }
        average+=(total/this.grades.length);
        return average;
    } 

    public void passOrFail(){
        if(this.getAverage() >= 10){
            System.out.println("The student passed.");
        }else{
            System.out.println("The student failed.");
        }
    }
}

public class Main{
    public static void main(String[] args) {
        int[] grades =  {20, 12, 13};
         GradeCalculator std = new GradeCalculator("vary", "Ui88", grades);
         std.passOrFail();
    }
}