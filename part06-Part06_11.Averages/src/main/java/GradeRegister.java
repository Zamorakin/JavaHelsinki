
import java.util.ArrayList;

public class GradeRegister {

    private ArrayList<Integer> grades;
    private ArrayList<Integer> examPts;
    
    public GradeRegister() {
        this.grades = new ArrayList<>();
        this.examPts = new ArrayList<>();
    }

    public void addGradeBasedOnPoints(int points) {
        this.examPts.add(points);
        this.grades.add(pointsToGrade(points));
    }

    public int numberOfGrades(int grade) {
        int count = 0;
        for (int received : this.grades) {
            if (received == grade) {
                count++;
            }
        }

        return count;
    }

    public static int pointsToGrade(int points) {

        int grade = 0;
        if (points < 50) {
            grade = 0;
        } else if (points < 60) {
            grade = 1;
        } else if (points < 70) {
            grade = 2;
        } else if (points < 80) {
            grade = 3;
        } else if (points < 90) {
            grade = 4;
        } else {
            grade = 5;
        }

        return grade;
    }

    public double averageOfGrades() {

        int avg = 0;
        int num = 0;

        for (Integer list : grades) {
            avg += list;
            num++;
            double tru = (double) avg / num;
            
            if (num == grades.size()) { //returns if num is equal to grades num of integers. 
                return tru;
            }
        }
        if (grades.isEmpty()) {
            return -1;
        }
        return -1;
    }
    
    public double averageOfPoints(){ 
        int avgOf = 0;
        int numOf = 0;
        for (Integer list : examPts) {
            avgOf +=list;
            numOf++;
            
            double avgPts = (double) avgOf/numOf;
            
            if (numOf == examPts.size()){
                return avgPts;
            }
        }
        return -1;
    }
}
