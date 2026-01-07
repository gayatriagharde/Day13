/*
GARBAGE COLLECTOR

In C++, It is the responsibility of the programmer to allocate as well as to de- allocate the memory otherwise the
corresponding memory will be blocked and we will get OutOfMemoryError.
In Java, Programmer is responsible to allocate the memory, memory de-allocation will be automatically done by
garbage collector.
Garbage Collector will scan the heap area, identify which objects are not in use (The objects which does not contain any
references) and it will delete those objects which are not in use.

There are 3 ways we can make an object eligible for GC.
1) Assigning null literal to reference variable :
 Employee e1 = new Employee(111,"Ravi");
 e1 = null;
2) Creating an Object inside a method :
public void createObject()
{
Employee e2 = new Employee();
}
Here we are creating Employee object inside the method so, once the method execution is over then e2 will be deleted
from the Stack Frame and the employee object will become eligible for GC.
3) Assigning new Object to the old existing reference variable:
Employee e3 = new Employee();
e3 = new Employee();
Earlier e3 variable was poting to Employee object after that a new Employee Object is created which is pointing
to another memory location so the first object is eligible for GC.

 */
class Customer
{
    private String name;
    private int id;
    public Customer(String name , int id) //constructor
    {
        super();
        this.name=name;
        this.id=id;
    }
    public void setId(int id) //setter
    {
        this.id=id;
    }
    public int getId() //getter
    {
        return this.id;
    }
}
public class basciGarbageCollector {
    public static void main(String[] args) {

        int val = 100;
        Customer c = new Customer("Ravi",2);
        m1(c); //GC [1 object, 3000x is eligible 4 GC]
        System.out.println(c.getId());
    }
    public static void m1(Customer cust) //cust = c
    {
        cust.setId(5);
        cust = new Customer("Rahul",7);
        cust.setId(9);
        System.out.println(cust.getId());
    }
}

