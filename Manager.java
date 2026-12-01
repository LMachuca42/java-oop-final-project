public class Manager extends FullTimeEmployee {

    private double bonus;

    public Manager(int id,String name, double salary, double bonus) {
super(id, name, salary);
this.bonus = bonus;
    }
//so whats needed is the name, id, salary, and also bonus(as of right now bonus is only for manager)
    @Override
    public double calculatePay() {
        return super.calculatePay() + bonus;
    }
}

//its similar to employee but manager gets a bonus with his/her pay.