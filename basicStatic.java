/*
==> static variable memory allocation + Initialization
It will allocate the memory for all the static data members, here all the static data member will get the default values so
if we have static int x = 100;
then for variable x memory will be allocated and now it will initialize with default value i.e 0, even the variable is
final.

==> All static variables are initialized with default value even they are declared as final.
==> In java, a class is not loaded automatically, it is loaded based on the
    user request so static block will not be executed everytime, It depends upon whether class is loaded or not.
==> If we don't declare static variable before static block execution then we can perform write operation(Initialization is
    possible) but read operation is not possible directly otherwise we will get an error Illegal forward reference, It is
    possible with class name bacuse now compiler knows that it is coming from class area OR Method area.
==> Our initializer (static + instance) must be completed normally so, we can't write any kind of return statement or any
    statement which transfer the control from the initializer.

Static block :
==> It is a special block in java which is automatically executed at the time of loading the .class file into JVM memory.
static
{
System.out.println("Static Block");
}
Static blocks are executed only once because in java we can load the .class files only once.
If we have more than one static block in a class then it will be executed according to the order
[Top to bottom]
The main purpose of static block to initialize the static data member of the class so, it is also known as
static initializer.
If we have static blank final field then it must be initialized inside static block only.
static final int A;
{
}
A = 100;
//static blank final field static
static blocks are executed before main method.


Variable Memory Allocation and Initialization :
1) static field OR Class variable :
   Memory allocation done at prepare phase of class loading and initialized with default value even variable is final.
   It will initialized with Original value (If provided by user at the time of declaration) at class initialization phase.
   When JVM will shutdown then during the shutdown phase class will be un-loaded so static data members are destroyed.
   They have long life.
2) Non static field OR Instance variable
   Memory allocation done at the time of object creation using new keyword (Instantiation) and initialized as a part
   of Constructor with default values even the variable is final. [Object class-> at the time of declaration -> instance
   block -> constructor]
    When object is eligible for GC then object is destroyed and all the non static data memebers are also destroyed with
    corresponding object. It has lower life in comparison to static data members becuase they belongs to object.
3) Local Variable
   Memory allocation done at stack area (Stack Frame) and developer is responsible to initialize the variable before use.
   Once metod execution is over, It will be deleted from stack Frame henec it has shortest life.
4) Parameter variable
   Memory allocation done at stack area (Stack Frame) and end user is responsible to pass the value at runtime. Once
   metod execution is over, It will be deleted from stack Frame henec it has shortest

*/

class Demo{


    static {

        i = 100; //Initialization is possible System.out.println(i); //Invalid Illegal Forward Reference
        System.out.println(Demo.i); //valid
    }
    static int i;
}

public class basicStatic
{
    public static void main(String[] args)
    {
      System.out.println(Demo.i);
    }
}
