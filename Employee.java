public abstract class Employee {

private int id;
private String name;

public static int totalEmployees = 0;

  public Employee(int id, String name) {
        this.id = id;
        this.name = name;
        totalEmployees++;
 }

public int getId() {
        return id;
}

public String getName() {
        return name;
    }

    public abstract double calculatePay();
}

//this is for all employees but specifcally this is just for common info thats not supposed to be altered. like the names and id is for all classes.
//i don't know if itll make sense to you guys but yall can see what i mean im bad at explaining