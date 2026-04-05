
interface Comrade {
    String name();

    double price();

    double mark();
}

class Num1 implements Comrade {
    String name;
    double price;
    double mark;

    Num1(String name, double price, double mark) {
        this.name = name;
        this.price = price;
        this.mark = mark;
    }

    @Override
    public String name() {
        return this.name;
    }

    @Override
    public double price() {
        return this.price;
    }

    @Override
    public double mark() {
        return this.mark;
    }
}

class Num2 implements Comrade {
    String name;
    double price;
    double mark;

    Num2(String name, double price, double mark) {
        this.name = name;
        this.price = price;
        this.mark = mark;
    }

    @Override
    public String name() {
        return this.name;
    }

    @Override
    public double price() {
        return this.price;
    }

    @Override
    public double mark() {
        return this.mark;
    }
}

class Num3 implements Comrade {
    String name;
    double price;
    double mark;

    Num3(String name, double price, double mark) {
        this.name = name;
        this.price = price;
        this.mark = mark;
    }

    @Override
    public String name() {
        return this.name;
    }

    @Override
    public double price() {
        return this.price;
    }

    @Override
    public double mark() {
        return this.mark;
    }
}

class Main {
    public static void main(String[] args) {
        Comrade n1 = new Num1("Сыр", 199.99, 4.9);
        Comrade n2 = new Num2("Колбасу", 235.50, 5.0);
        Comrade n3 = new Num3("Молоко", 150.65, 4.75);

        User u1 = new User1("Вадим");
        User u2 = new User2("Кирилл");
        User u3 = new User3("Егор");

        All a1 = new All("0", 0, 0, "0");
        a1.last(u1, n1);
        a1.last(u2, n2);
        a1.last(u3, n3);

    }
}

interface User {
    void login();

    void pass();

    String nick();
}

class User1 implements User {
    String nick;

    User1(String nick) {
        this.nick = nick;
    }

    @Override
    public void login() {
        System.out.println(this.nick + " logged");
    }

    @Override
    public void pass() {
        System.out.println(this.nick + " passed");
    }

    @Override
    public String nick() {
        return this.nick;
    }
}

class User2 implements User {
    String nick;

    User2(String name) {
        this.nick = name;
    }

    @Override
    public void login() {
        System.out.println(this.nick + " logged");
    }

    @Override
    public void pass() {
        System.out.println(this.nick + " passed");
    }

    @Override
    public String nick() {
        return this.nick;
    }
}

class User3 implements User {
    String nick;

    User3(String name) {
        this.nick = name;
    }

    @Override
    public void login() {
        System.out.println(this.nick + " logged");
    }

    @Override
    public void pass() {
        System.out.println(this.nick + " passed");
    }

    @Override
    public String nick() {
        return this.nick;
    }
}

class All implements Comrade, User {
    String name;
    double price;
    double mark;
    String nick;

    All(String name, double price, double mark, String nick) {
        this.name = name;
        this.price = price;
        this.mark = mark;
        this.nick = nick;
    }

    @Override
    public String name() {
        return this.name;
    }

    @Override
    public double price() {
        return this.price;
    }

    @Override
    public double mark() {
        return this.mark;
    }

    @Override
    public void login() {
        System.out.println(this.nick + " logged");
    }

    @Override
    public void pass() {
        System.out.println(this.nick + " passed");
    }

    @Override
    public String nick() {
        return this.nick;
    }

    public void last(User user, Comrade product) {
        System.out.println(user.nick() + " купил " + product.name());
    }

}