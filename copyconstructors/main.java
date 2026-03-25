package copyconstructors;

public class main {
    public static void mai(String[] args) {
       // int salary[]={100000,130000,150000};
       // employee e1= new employee(1, "Mayur",salary );
       // employee e2= new employee(e1);
       // e1.display();
       // e2.salary[0]=90000;
       // e2.display();
       // e1.display();
       int transactions[]={50000,70000,20000,10000,100000};
       bankaccount b1= new bankaccount(123,10000000,"Mayur",transactions);
       bankaccount b2= new bankaccount(b1);
       b1.bankdisplay();
       b2.bankdisplay();
       b2.setaccno(124);
       b2.setbankbalance(999999);
       b2.setname("sunny");
       
       b2.bankdisplay();
    }
}
