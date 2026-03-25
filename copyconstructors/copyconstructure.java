package copyconstructors;
public class copyconstructure {
    int roll;
    String name;
    String Password;
    int marks[];
    copyconstructure(int roll, String name, String Password, int[] marks) {
        this.roll = roll;
        this.name = name;
        this.Password = Password;
        this.marks=new int [marks.length];
        for (int i=0;i<marks.length;i++){
            this.marks[i]=marks[i];
        }
        
    }
    copyconstructure(copyconstructure c1) {
        this.roll = c1.roll;
        this.name = c1.name;
        this.Password = c1.Password;
        this.marks= new int[c1.marks.length];
        for(int i=0;i<c1.marks.length;i++){
            this.marks[i]=c1.marks[i];
        }
    }
    void getinfo() {
        System.out.println(this.roll + " " + this.name + " " + this.Password +" "+"Marks:");
        for(int m: marks){
            System.out.print(m+" ");
        }
        System.out.println();
    }
}
class oops {
    public static void main(String[] args) {
        int[] marks = {90, 85, 88};
        copyconstructure c1 = new copyconstructure(10, "mayur", "jbkjaf", marks);
        copyconstructure c2 = new copyconstructure(c1);
        c1.getinfo();
        c2.Password = "mayur";
        c2.marks[0]=900;
        c2.getinfo();
    }
}
