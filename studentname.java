public class studentname {
    int id;
    String name;
    studentname(int id,String name){
        this.id=id;
        this.name=name;
    }
    public static void main(String[] args) {
    studentname s1= new studentname(1,"mayur");
    System.out.println(s1.id);
    System.out.println(s1.name);
    }
}
