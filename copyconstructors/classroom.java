package copyconstructors;
public class classroom {
    String className;
    int studentRolls[];
    int studentMarks[][];
    classroom(String classname,int studentRolls[], int studentMarks[][]){
        this.className=classname;
        this.studentRolls=studentRolls;
        for (int i=0;i<studentRolls.length;i++){
            this.studentRolls[i]=studentRolls[i];
        }
        this.studentMarks=studentMarks;
        for (int i=0;i<studentMarks.length;i++){
            for (int j=0;j<studentMarks[i].length;j++){
                this.studentMarks[i][j]=studentMarks[i][j];
            }
        }
    }
        classroom(classroom c1){
            this.className=c1.className;
            this.studentRolls=c1.studentRolls;
            for (int i=0;i<c1.studentRolls.length;i++){
            this.studentRolls[i]=c1.studentRolls[i];
        }
        this.studentMarks=c1.studentMarks;
         for (int i=0;i<c1.studentMarks.length;i++){
            for (int j=0;j<c1.studentMarks[i].length;j++){
                this.studentMarks[i][j]=c1.studentMarks[i][j];
            }
        }
        
        }

    // Setter for className
    public void setClassName(String className) {
        this.className = className;
    }

    // Getter for className
    public String getClassName() {
        return className;
    }

    // Setter for studentRolls
    public void setStudentRolls(int[] studentRolls) {
        this.studentRolls = new int[studentRolls.length];
        for (int i = 0; i < studentRolls.length; i++) {
            this.studentRolls[i] = studentRolls[i];
        }
    }

    // Getter for studentRolls
    public int[] getStudentRolls() {
        return studentRolls;
    }

    // Setter for studentMarks
    public void setStudentMarks(int[][] studentMarks) {
        this.studentMarks = new int[studentMarks.length][];
        for (int i = 0; i < studentMarks.length; i++) {
            this.studentMarks[i] = new int[studentMarks[i].length];
            for (int j = 0; j < studentMarks[i].length; j++) {
                this.studentMarks[i][j] = studentMarks[i][j];
            }
        }
    }

    // Getter for studentMarks
    public int[][] getStudentMarks() {
        return studentMarks;
    }

    // Display method
    public void display() {
        System.out.println("Class Name: " + className);
        System.out.print("Student Rolls: ");
        if (studentRolls != null) {
            for (int roll : studentRolls) {
                System.out.print(roll + " ");
            }
        }
        System.out.println();
        System.out.println("Student Marks:");
        if (studentMarks != null) {
            for (int i = 0; i < studentMarks.length; i++) {
                System.out.print("Student " + (i + 1) + ": ");
                if (studentMarks[i] != null) {
                    for (int mark : studentMarks[i]) {
                        System.out.print(mark + " ");
                    }
                }
                System.out.println();
            }
        }
    }
}