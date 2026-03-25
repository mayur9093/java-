package projectoops;

abstract class menuitem {
    double price;
    menuitem(double price) {
        this.price = price;
    }
    abstract double calculateprice();
    void display() {
        System.out.println("Price " + price);
    }
}

class pizza extends menuitem {
    int toppings;
    String size;
    pizza(int toppings, String size, double price) {
        super(price);
        this.toppings = toppings;
        this.size = size;
    }
    @Override
    double calculateprice() {
        return price + (toppings * 20);
    }
}

class Burger extends menuitem {
    boolean extrachees;
    String type;
    Burger(boolean extrachees, String type, double price) {
        super(price);
        this.extrachees = extrachees;
        this.type = type;
    }
    @Override
    double calculateprice() {
        if (extrachees) {
            return price + 100;
        }
        return price;
    }
    @Override
    void display() {
        System.out.println("Price " + calculateprice());
    }
}

class drink extends menuitem {
    String size;
    boolean iscold;
    drink(double price, String size, boolean iscold) {
        super(price);
        this.iscold = iscold;
        this.size = size;
    }
    @Override
    double calculateprice() {
        return price;
    }
    @Override
    void display() {
        System.out.println("Price " + calculateprice() + " Size " + size + " Cold: " + iscold);
    }
}
