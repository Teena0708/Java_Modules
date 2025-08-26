class Employee{
    String name;
    double Salary;
    Employee(String name,double Salary){
        this.name = name;
        this.Salary = Salary;
    }
    void show(){
        System.out.println("Name : " + name + ", Salary:" + Salary);
    }
}
