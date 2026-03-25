class constructure {
    int id;
    String student;
    constructure(int i,String name){
        id=i;
        student=name;
        System.out.println(id+" constucture "+student);
    }
    public static void main(String[] args) {
        constructure c1 = new constructure(23,"mayur");
        System.out.println(c1);
    }
}
