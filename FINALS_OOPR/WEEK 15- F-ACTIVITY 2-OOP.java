import java.util.ArrayList;
import java.util.Scanner;

// abstract parent class para sa program 1
abstract class Animal {
    // nakatagong pangalan ng hayop
    private String name;

    // constructor para sa pangalan
    public Animal(String name) {
        this.name = name;
    }

    // getter para sa pangalan
    public String getName() {
        return name;
    }

    // abstract method para sa tunog
    public abstract String makeSound();
}

// child class na dog
class Dog extends Animal {
    // tinatawag ang parent constructor
    public Dog(String name) {
        super(name);
    }

    // nagbabalik ng bark
    @Override
    public String makeSound() {
        return "Bark";
    }
}

// child class na cat
class Cat extends Animal {
    // tinatawag ang parent constructor
    public Cat(String name) {
        super(name);
    }

    // nagbabalik ng meow
    @Override
    public String makeSound() {
        return "Meow";
    }
}

// abstract parent class para sa program 2
abstract class Shape {
    // nakatagong pangalan ng hugis
    private String name;

    // constructor para sa pangalan
    public Shape(String name) {
        this.name = name;
    }

    // getter para sa pangalan
    public String getName() {
        return name;
    }

    // abstract method para sa area
    public abstract double calculateArea();
}

// child class na rectangle
class Rectangle extends Shape {
    // pribadong haba at lapad
    private double length;
    private double width;

    // constructor para sa rectangle
    public Rectangle(String name, double length, double width) {
        super(name);
        this.length = length;
        this.width = width;
    }

    // kinukwenta ang area ng rectangle
    @Override
    public double calculateArea() {
        return length * width;
    }
}

// child class na circle
class Circle extends Shape {
    // pribadong radius
    private double radius;

    // constructor para sa circle
    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    // kinukwenta ang area ng circle
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// abstract parent class para sa program 3
abstract class Employee {
    // pribadong id at pangalan
    private String employeeId;
    private String name;

    // constructor para sa employee
    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    // getter para sa employee id
    public String getEmployeeId() {
        return employeeId;
    }

    // getter para sa pangalan
    public String getName() {
        return name;
    }

    // abstract method para sa sahod
    public abstract double calculatePay();
}

// child class na salaried employee
class SalariedEmployee extends Employee {
    // pribadong fixed pay
    private double fixedPay;

    // constructor para sa salaried employee
    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        this.fixedPay = fixedPay;
    }

    // nagbabalik ng fixed pay
    @Override
    public double calculatePay() {
        return fixedPay;
    }
}

// child class na hourly employee
class HourlyEmployee extends Employee {
    // pribadong oras at rate
    private double hoursWorked;
    private double hourlyRate;

    // constructor para sa hourly employee
    public HourlyEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
        super(employeeId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    // kinukwenta ang sahod base sa oras at rate
    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}

// abstract parent class para sa program 4
abstract class Delivery {
    // pribadong tracking number
    private String trackingNumber;

    // constructor para sa delivery
    public Delivery(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    // getter para sa tracking number
    public String getTrackingNumber() {
        return trackingNumber;
    }

    // abstract method para sa delivery fee
    public abstract double calculateFee();
}

// child class na standard delivery
class StandardDelivery extends Delivery {
    // pribadong base fee
    private double baseFee;

    // constructor para sa standard delivery
    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber);
        this.baseFee = baseFee;
    }

    // nagbabalik ng base fee
    @Override
    public double calculateFee() {
        return baseFee;
    }
}

// child class na express delivery
class ExpressDelivery extends Delivery {
    // pribadong base fee at surcharge
    private double baseFee;
    private double expressSurcharge;

    // constructor para sa express delivery
    public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge) {
        super(trackingNumber);
        this.baseFee = baseFee;
        this.expressSurcharge = expressSurcharge;
    }

    // pinagsasama ang base fee at express surcharge
    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }
}

// abstract parent class para sa program 5
abstract class Student {
    // pribadong student id at pangalan
    private String studentId;
    private String name;

    // constructor para sa student
    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    // getter para sa student id
    public String getStudentId() {
        return studentId;
    }

    // getter para sa pangalan
    public String getName() {
        return name;
    }

    // abstract method para sa grado
    public abstract double calculateGrade();
}

// child class na lecture student
class LectureStudent extends Student {
    // pribadong quiz at exam scores
    private double quizScore;
    private double examScore;

    // constructor para sa lecture student
    public LectureStudent(String studentId, String name, double quizScore, double examScore) {
        super(studentId, name);
        this.quizScore = quizScore;
        this.examScore = examScore;
    }

    // 40 percent quiz at 60 percent exam
    @Override
    public double calculateGrade() {
        return (quizScore * 0.40) + (examScore * 0.60);
    }
}

// child class na lab student
class LabStudent extends Student {
    // pribadong activity at practical scores
    private double activityScore;
    private double practicalScore;

    // constructor para sa lab student
    public LabStudent(String studentId, String name, double activityScore, double practicalScore) {
        super(studentId, name);
        this.activityScore = activityScore;
        this.practicalScore = practicalScore;
    }

    // 50 percent activity at 50 percent practical
    @Override
    public double calculateGrade() {
        return (activityScore * 0.50) + (practicalScore * 0.50);
    }
}

// abstract parent class para sa program 6
abstract class RentalVehicle {
    // pribadong plate number at rental days
    private String plateNumber;
    private int rentalDays;

    // constructor na may validation sa rental days
    public RentalVehicle(String plateNumber, int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental days must be at least 1");
        }
        this.plateNumber = plateNumber;
        this.rentalDays = rentalDays;
    }

    // getter para sa plate number
    public String getPlateNumber() {
        return plateNumber;
    }

    // getter para sa rental days
    public int getRentalDays() {
        return rentalDays;
    }

    // abstract method para sa rental cost
    public abstract double calculateRentalCost();
}

// child class na car
class Car extends RentalVehicle {
    // pribadong daily rate ng car
    private double dailyRate = 1500.0;

    // constructor para sa car
    public Car(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    // kinukwenta ang bayad sa car
    @Override
    public double calculateRentalCost() {
        return getRentalDays() * dailyRate;
    }
}

// child class na motorcycle
class Motorcycle extends RentalVehicle {
    // pribadong daily rate ng motorcycle
    private double dailyRate = 600.0;

    // constructor para sa motorcycle
    public Motorcycle(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    // kinukwenta ang bayad na may 10 percent discount kung 3 araw o higit pa
    @Override
    public double calculateRentalCost() {
        double total = getRentalDays() * dailyRate;
        if (getRentalDays() >= 3) {
            total = total * 0.90;
        }
        return total;
    }
}

// child class na van
class Van extends RentalVehicle {
    // pribadong daily rate at cleaning fee ng van
    private double dailyRate = 2000.0;
    private double cleaningFee = 500.0;

    // constructor para sa van
    public Van(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    // kinukwenta ang bayad kasama ang cleaning fee
    @Override
    public double calculateRentalCost() {
        return (getRentalDays() * dailyRate) + cleaningFee;
    }
}

// abstract parent class para sa program 7
abstract class BankAccount {
    // pribadong account number at balance
    private String accountNumber;
    private double balance;

    // constructor na nagbabawal ng negatibong opening balance
    public BankAccount(String accountNumber, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    // getter para sa account number
    public String getAccountNumber() {
        return accountNumber;
    }

    // getter para sa balance
    public double getBalance() {
        return balance;
    }

    // tumatanggap lamang ng positibong deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // protected method para magbawas ng balanse
    protected boolean debit(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    // abstract method para sa withdraw
    public abstract boolean withdraw(double amount);
}

// child class na savings account
class SavingsAccount extends BankAccount {
    // pribadong minimum balance na dapat matira
    private double minimumBalance = 500.0;

    // constructor para sa savings account
    public SavingsAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    // nagwi-withdraw kung hindi bababa sa 500 ang matitira
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || (getBalance() - amount) < minimumBalance) {
            return false;
        }
        return debit(amount);
    }
}

// child class na checking account
class CheckingAccount extends BankAccount {
    // pribadong withdrawal fee
    private double withdrawalFee = 20.0;

    // constructor para sa checking account
    public CheckingAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    // nagwi-withdraw kasama ang 20 fee kung sapat ang balanse
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        double totalNeeded = amount + withdrawalFee;
        if (totalNeeded > getBalance()) {
            return false;
        }
        return debit(totalNeeded);
    }
}

// abstract parent class para sa program 8
abstract class LibraryItem {
    // pribadong item id, title, at days overdue
    private String itemId;
    private String title;
    private int daysOverdue;

    // constructor para sa library item
    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }

    // setter na hindi tumatanggap ng negatibong days overdue
    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) {
            throw new IllegalArgumentException("Days overdue cannot be negative");
        }
        this.daysOverdue = daysOverdue;
    }

    // getter para sa days overdue
    public int getDaysOverdue() {
        return daysOverdue;
    }

    // getter para sa title
    public String getTitle() {
        return title;
    }

    // abstract method para sa late fee
    public abstract double calculateLateFee();
}

// child class na book
class Book extends LibraryItem {
    // pribadong rate kada araw
    private double ratePerDay = 5.0;

    // constructor para sa book
    public Book(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    // 5 kada araw
    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * ratePerDay;
    }
}

// child class na magazine
class Magazine extends LibraryItem {
    // pribadong rate at maximum fee
    private double ratePerDay = 3.0;
    private double maxFee = 30.0;

    // constructor para sa magazine
    public Magazine(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    // 3 kada araw na hanggang 30 lamang
    @Override
    public double calculateLateFee() {
        double fee = getDaysOverdue() * ratePerDay;
        if (fee > maxFee) {
            return maxFee;
        }
        return fee;
    }
}

// child class na dvd
class DVD extends LibraryItem {
    // pribadong rate kada araw
    private double ratePerDay = 10.0;

    // constructor para sa dvd
    public DVD(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    // 10 kada araw
    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * ratePerDay;
    }
}

// abstract parent class para sa program 9
abstract class Product {
    // pribadong pangalan, unit price, at quantity
    private String name;
    private double unitPrice;
    private int quantity;

    // constructor na may validation sa unit price at quantity
    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0 || quantity < 1) {
            throw new IllegalArgumentException("Invalid unit price or quantity");
        }
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    // getter para sa pangalan
    public String getName() {
        return name;
    }

    // getter para sa quantity
    public int getQuantity() {
        return quantity;
    }

    // nagbabalik ng unit price beses quantity
    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    // abstract method para sa subtotal
    public abstract double calculateSubtotal();
}

// child class na regular product
class RegularProduct extends Product {
    // constructor para sa regular product
    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    // base subtotal ang ginagamit
    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

// child class na discounted product
class DiscountedProduct extends Product {
    // pribadong discount percent
    private double discountPercent;

    // constructor para sa discounted product
    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        super(name, unitPrice, quantity);
        this.discountPercent = discountPercent;
    }

    // binabawasan ang base subtotal ayon sa discount percent
    @Override
    public double calculateSubtotal() {
        double base = getBaseSubtotal();
        return base - (base * (discountPercent / 100.0));
    }
}

// child class na bundle product
class BundleProduct extends Product {
    // pribadong unit price
    private double unitPrice;

    // constructor para sa bundle product
    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
        this.unitPrice = unitPrice;
    }

    // bayad ng 2 units sa bawat 3 units at buong bayad sa sobra
    @Override
    public double calculateSubtotal() {
        int qty = getQuantity();
        int groupsOfThree = qty / 3;
        int remaining = qty % 3;
        int chargedUnits = (groupsOfThree * 2) + remaining;
        return chargedUnits * unitPrice;
    }
}

// abstract parent class para sa program 10
abstract class UtilityAccount {
    // pribadong account number at account holder
    private String accountNumber;
    private String accountHolder;

    // constructor para sa utility account
    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }

    // getter para sa account number
    public String getAccountNumber() {
        return accountNumber;
    }

    // getter para sa account holder
    public String getAccountHolder() {
        return accountHolder;
    }

    // abstract method para sa bill
    public abstract double calculateBill();
}

// child class na electricity account
class ElectricityAccount extends UtilityAccount {
    // pribadong usage sa kwh
    private double usageKwh;

    // constructor na nagbabawal ng negatibong usage
    public ElectricityAccount(String accountNumber, String accountHolder, double usageKwh) {
        super(accountNumber, accountHolder);
        if (usageKwh < 0) {
            throw new IllegalArgumentException("Usage cannot be negative");
        }
        this.usageKwh = usageKwh;
    }

    // 10 sa unang 100 kwh tapos 15 sa sobra
    @Override
    public double calculateBill() {
        if (usageKwh <= 100) {
            return usageKwh * 10.0;
        }
        return (100 * 10.0) + ((usageKwh - 100) * 15.0);
    }
}

// child class na water account
class WaterAccount extends UtilityAccount {
    // pribadong usage sa cubic meters
    private double usageCubicMeters;

    // constructor na nagbabawal ng negatibong usage
    public WaterAccount(String accountNumber, String accountHolder, double usageCubicMeters) {
        super(accountNumber, accountHolder);
        if (usageCubicMeters < 0) {
            throw new IllegalArgumentException("Usage cannot be negative");
        }
        this.usageCubicMeters = usageCubicMeters;
    }

    // 20 sa unang 10 cubic meters tapos 35 sa sobra
    @Override
    public double calculateBill() {
        if (usageCubicMeters <= 10) {
            return usageCubicMeters * 20.0;
        }
        return (10 * 20.0) + ((usageCubicMeters - 10) * 35.0);
    }
}

// child class na internet account
class InternetAccount extends UtilityAccount {
    // pribadong usage sa gb
    private double usageGb;

    // constructor na nagbabawal ng negatibong usage
    public InternetAccount(String accountNumber, String accountHolder, double usageGb) {
        super(accountNumber, accountHolder);
        if (usageGb < 0) {
            throw new IllegalArgumentException("Usage cannot be negative");
        }
        this.usageGb = usageGb;
    }

    // 999 plus 10 sa bawat gb na lagpas sa 100 gb
    @Override
    public double calculateBill() {
        if (usageGb <= 100) {
            return 999.0;
        }
        return 999.0 + ((usageGb - 100) * 10.0);
    }
}

// pangunahing klase na may menu ng lahat ng programa
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1 Animal Sound Simulator");
            System.out.println("2 Area Calculator");
            System.out.println("3 Employee Pay Calculator");
            System.out.println("4 Delivery Fee Calculator");
            System.out.println("5 Student Grade Calculator");
            System.out.println("6 Vehicle Rental Billing System");
            System.out.println("7 Bank Account Withdrawal Simulator");
            System.out.println("8 Library Late Fee System");
            System.out.println("9 Online Store Checkout System");
            System.out.println("10 Campus Utility Billing System");
            System.out.println("0 Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter dog name: ");
                String dogName = sc.nextLine();
                System.out.print("Enter cat name: ");
                String catName = sc.nextLine();

                Animal a1 = new Dog(dogName);
                Animal a2 = new Cat(catName);

                System.out.println(a1.getName() + ": " + a1.makeSound());
                System.out.println(a2.getName() + ": " + a2.makeSound());

            } else if (choice == 2) {
                System.out.print("Enter rectangle length: ");
                double length = sc.nextDouble();
                System.out.print("Enter rectangle width: ");
                double width = sc.nextDouble();
                System.out.print("Enter circle radius: ");
                double radius = sc.nextDouble();
                sc.nextLine();

                Shape s1 = new Rectangle("Rectangle", length, width);
                Shape s2 = new Circle("Circle", radius);

                System.out.printf("Rectangle (%.0f x %.0f): %.2f%n", length, width, s1.calculateArea());
                System.out.printf("Circle (radius %.0f): %.2f%n", radius, s2.calculateArea());

            } else if (choice == 3) {
                System.out.print("Enter salaried employee id: ");
                String id1 = sc.nextLine();
                System.out.print("Enter salaried employee name: ");
                String name1 = sc.nextLine();
                System.out.print("Enter fixed pay: ");
                double fixedPay = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter hourly employee id: ");
                String id2 = sc.nextLine();
                System.out.print("Enter hourly employee name: ");
                String name2 = sc.nextLine();
                System.out.print("Enter hours worked: ");
                double hours = sc.nextDouble();
                System.out.print("Enter hourly rate: ");
                double rate = sc.nextDouble();
                sc.nextLine();

                Employee e1 = new SalariedEmployee(id1, name1, fixedPay);
                Employee e2 = new HourlyEmployee(id2, name2, hours, rate);

                System.out.printf("%s | %s | PHP %.2f%n", e1.getEmployeeId(), e1.getName(), e1.calculatePay());
                System.out.printf("%s | %s | PHP %.2f%n", e2.getEmployeeId(), e2.getName(), e2.calculatePay());

            } else if (choice == 4) {
                System.out.print("Enter standard tracking number: ");
                String t1 = sc.nextLine();
                System.out.print("Enter standard base fee: ");
                double base1 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter express tracking number: ");
                String t2 = sc.nextLine();
                System.out.print("Enter express base fee: ");
                double base2 = sc.nextDouble();
                System.out.print("Enter express surcharge: ");
                double surcharge = sc.nextDouble();
                sc.nextLine();

                Delivery d1 = new StandardDelivery(t1, base1);
                Delivery d2 = new ExpressDelivery(t2, base2, surcharge);

                System.out.printf("%s | Standard | PHP %.2f%n", d1.getTrackingNumber(), d1.calculateFee());
                System.out.printf("%s | Express | PHP %.2f%n", d2.getTrackingNumber(), d2.calculateFee());

            } else if (choice == 5) {
                System.out.print("Enter lecture student id: ");
                String sid1 = sc.nextLine();
                System.out.print("Enter lecture student name: ");
                String sname1 = sc.nextLine();
                System.out.print("Enter quiz score: ");
                double quiz = sc.nextDouble();
                System.out.print("Enter exam score: ");
                double exam = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter lab student id: ");
                String sid2 = sc.nextLine();
                System.out.print("Enter lab student name: ");
                String sname2 = sc.nextLine();
                System.out.print("Enter activity score: ");
                double activity = sc.nextDouble();
                System.out.print("Enter practical score: ");
                double practical = sc.nextDouble();
                sc.nextLine();

                Student st1 = new LectureStudent(sid1, sname1, quiz, exam);
                Student st2 = new LabStudent(sid2, sname2, activity, practical);

                System.out.printf("%s | %s | %.2f%n", st1.getStudentId(), st1.getName(), st1.calculateGrade());
                System.out.printf("%s | %s | %.2f%n", st2.getStudentId(), st2.getName(), st2.calculateGrade());

            } else if (choice == 6) {
                System.out.print("Enter car plate number: ");
                String p1 = sc.nextLine();
                System.out.print("Enter car rental days: ");
                int days1 = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter motorcycle plate number: ");
                String p2 = sc.nextLine();
                System.out.print("Enter motorcycle rental days: ");
                int days2 = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter van plate number: ");
                String p3 = sc.nextLine();
                System.out.print("Enter van rental days: ");
                int days3 = sc.nextInt();
                sc.nextLine();

                RentalVehicle[] vehicles = {
                    new Car(p1, days1),
                    new Motorcycle(p2, days2),
                    new Van(p3, days3)
                };

                double total = 0;
                // iniikot ang bawat sasakyan upang makuha ang singil at kabuuang bayad
                for (RentalVehicle v : vehicles) {
                    total += v.calculateRentalCost();
                }

                System.out.printf("Car: PHP %.2f | Motorcycle: PHP %.2f | Van: PHP %.2f%n",
                        vehicles[0].calculateRentalCost(),
                        vehicles[1].calculateRentalCost(),
                        vehicles[2].calculateRentalCost());
                System.out.printf("Combined total: PHP %.2f%n", total);

            } else if (choice == 7) {
                System.out.print("Enter savings account number: ");
                String acc1 = sc.nextLine();
                System.out.print("Enter savings opening balance: ");
                double open1 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter checking account number: ");
                String acc2 = sc.nextLine();
                System.out.print("Enter checking opening balance: ");
                double open2 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter first withdrawal amount: ");
                double w1 = sc.nextDouble();
                System.out.print("Enter second withdrawal amount: ");
                double w2 = sc.nextDouble();
                sc.nextLine();

                BankAccount[] accounts = {
                    new SavingsAccount(acc1, open1),
                    new CheckingAccount(acc2, open2)
                };

                // iniikot ang bawat account upang subukan ang una at pangalawang withdraw
                for (BankAccount acc : accounts) {
                    acc.withdraw(w1);
                    double afterFirst = acc.getBalance();
                    boolean ok2 = acc.withdraw(w2);
                    double afterSecond = acc.getBalance();

                    if (acc instanceof SavingsAccount) {
                        System.out.printf("Savings: PHP %.2f after first | PHP %.2f after second%s%n",
                                afterFirst, afterSecond, ok2 ? "" : " rejected");
                    } else {
                        System.out.printf("Checking: PHP %.2f after first | PHP %.2f after second%s%n",
                                afterFirst, afterSecond, ok2 ? "" : " rejected");
                    }
                }

            } else if (choice == 8) {
                System.out.print("Enter book title: ");
                String bTitle = sc.nextLine();
                System.out.print("Enter book days overdue: ");
                int bDays = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter magazine title: ");
                String mTitle = sc.nextLine();
                System.out.print("Enter magazine days overdue: ");
                int mDays = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter dvd title: ");
                String dTitle = sc.nextLine();
                System.out.print("Enter dvd days overdue: ");
                int dDays = sc.nextInt();
                sc.nextLine();

                ArrayList<LibraryItem> items = new ArrayList<>();
                items.add(new Book("B1", bTitle, bDays));
                items.add(new Magazine("M1", mTitle, mDays));
                items.add(new DVD("D1", dTitle, dDays));

                double totalFees = 0;
                int countWithFee = 0;

                // iniikot ang lahat ng library items para kwentahin ang bayad at bilangin ang may fee
                for (LibraryItem item : items) {
                    double fee = item.calculateLateFee();
                    totalFees += fee;
                    if (fee > 0) {
                        countWithFee++;
                    }
                }

                System.out.printf("Book (%d days): PHP %.2f | Magazine (%d days): PHP %.2f | DVD (%d days): PHP %.2f%n",
                        items.get(0).getDaysOverdue(), items.get(0).calculateLateFee(),
                        items.get(1).getDaysOverdue(), items.get(1).calculateLateFee(),
                        items.get(2).getDaysOverdue(), items.get(2).calculateLateFee());
                System.out.printf("Total: PHP %.2f across %d items%n", totalFees, countWithFee);

            } else if (choice == 9) {
                System.out.print("Enter regular product name: ");
                String rName = sc.nextLine();
                System.out.print("Enter regular unit price: ");
                double rPrice = sc.nextDouble();
                System.out.print("Enter regular quantity: ");
                int rQty = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter discounted product name: ");
                String dName = sc.nextLine();
                System.out.print("Enter discounted unit price: ");
                double dPrice = sc.nextDouble();
                System.out.print("Enter discounted quantity: ");
                int dQty = sc.nextInt();
                System.out.print("Enter discount percent: ");
                double disc = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter bundle product name: ");
                String bName = sc.nextLine();
                System.out.print("Enter bundle unit price: ");
                double bPrice = sc.nextDouble();
                System.out.print("Enter bundle quantity: ");
                int bQty = sc.nextInt();
                sc.nextLine();

                ArrayList<Product> cart = new ArrayList<>();
                cart.add(new RegularProduct(rName, rPrice, rQty));
                cart.add(new DiscountedProduct(dName, dPrice, dQty, disc));
                cart.add(new BundleProduct(bName, bPrice, bQty));

                double grandTotal = 0;

                // iniikot ang mga produkto sa cart para makuha ang grand total
                for (Product p : cart) {
                    grandTotal += p.calculateSubtotal();
                }

                System.out.printf("%s (%d x PHP %.0f): PHP %.2f | %s (%d x PHP %.0f): PHP %.2f%n",
                        cart.get(0).getName(), cart.get(0).getQuantity(), rPrice, cart.get(0).calculateSubtotal(),
                        cart.get(1).getName(), cart.get(1).getQuantity(), dPrice, cart.get(1).calculateSubtotal());
                System.out.printf("%s (%d x PHP %.0f): PHP %.2f | Grand total: PHP %.2f%n",
                        cart.get(2).getName(), cart.get(2).getQuantity(), bPrice, cart.get(2).calculateSubtotal(),
                        grandTotal);

            } else if (choice == 10) {
                System.out.print("Enter electricity account number: ");
                String eAcc = sc.nextLine();
                System.out.print("Enter electricity usage in kwh: ");
                double eUsage = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter water account number: ");
                String wAcc = sc.nextLine();
                System.out.print("Enter water usage in cubic meters: ");
                double wUsage = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter internet account number: ");
                String iAcc = sc.nextLine();
                System.out.print("Enter internet usage in gb: ");
                double iUsage = sc.nextDouble();
                sc.nextLine();

                UtilityAccount[] accounts = {
                    new ElectricityAccount(eAcc, "Electricity", eUsage),
                    new WaterAccount(wAcc, "Water", wUsage),
                    new InternetAccount(iAcc, "Internet", iUsage)
                };

                double highest = -1;
                String highestType = "";

                // iniikot ang lahat ng utility accounts para hanapin ang pinakamataas na bill
                for (UtilityAccount acc : accounts) {
                    double bill = acc.calculateBill();
                    if (bill > highest) {
                        highest = bill;
                        highestType = acc.getAccountHolder();
                    }
                }

                System.out.printf("Electricity (%.0f kwh): PHP %.2f | Water (%.0f m3): PHP %.2f%n",
                        eUsage, accounts[0].calculateBill(),
                        wUsage, accounts[1].calculateBill());
                System.out.printf("Internet (%.0f gb): PHP %.2f | Highest bill: %s, PHP %.2f%n",
                        iUsage, accounts[2].calculateBill(),
                        highestType, highest);
            }

        } while (choice != 0);

        sc.close();
    }
}
