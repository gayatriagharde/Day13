/*
==> The Java Virtual Machine (JVM) is a core component of the Java Runtime Environment (JRE) that allows Java programs to run on any platform without modification.
==> JVM acts as an interpreter between Java bytecode and the underlying hardware, providing Java’s famous Write Once, Run Anywhere (WORA) capability.

Java source (.java) -> compiled by javac -> bytecode (.class)
JVM loads the bytecode, verifies it, links it, and then executes it
Execution may involve interpreting bytecode or using Just-In-Time (JIT) compilation to convert “hot” code into native machine code for performance

The entire JVM Architecture is divided into 3 sections
1) Class loader sub system
2) Runtime Data Areas (Memory Areas)
3) Execution Engine.


1) Class Loader sub System :
The Class loader sub system is responsible to load the .class file into JVM Memory.
In order to load the .class file into JVM memory class loader sub system follows Delegation
Hierarchy Algorithm.
Class loader sub system internally performs 3 tasks :
a) LOADING
b) LINKING
c) INITIALIZATION

   LOADING :
    In order to load the required .class file, JVM makes a request to class loader sub system. The class loader sub system
    follows delegation hierarchy algorithm to load the required .class files from different areas.
    To load the required .class file we have 3 different kinds of class loaders.
        1) Bootstrap/Primordial class loader
        2) Extension/Platform class loader
        3) Application/System class loader

  1)  Bootstrap/Primordial class Loader :-
       It is responsible for loading all the predefined .class files that means all API level predefined classes are loaded by
       Bootstrap class loader.
       It has the highest priority becuase Bootstrap class loader is the super class for Platform class
       loader.
       It loads the classes from the following path
       C -> Program files -> Java -> JDK -> lib -> jrt-fs.jar
  2) Platform/Extension class loader :
       It is responsible to load the required .class file which is given by some 3rd party in the form of jar file.
       It is the sub class of Bootstrap class loader and super class of Application class loader so it has more priority than
       Application class loader.
       It loads the required .class file from the following path.
       C -> Program files -> Java -> JDK -> lib -> ext -> ThirdParty.jar
       command to create the jar file :
       jar cf FileName.jar FileName.class
[If we want to compile more than one java file at a time then the command is : javac *.java]
  3) Application/System class loader :
       It is responsible to load all userdefined .class file into JVM memory.
       It has the lowest priority because it is the sub class Platform class loader.
       It loads the .class file from class path level or environment variable.

 -----------------------------------------------------------------------------------------------------------------------
 How Delegation Hierarchy algorithm works :-
-------------------------------------------------------------------------------------------------------------------------------------
Whenever JVM makes a request to class loader sub system to load the required .class file into JVM memory,
first of all, class loader sub system makes a request to Application class loader, Application class loader will
delegate(by pass) the request to the Extension class loader, Extension class loader will also delegate the request to
Bootstrap class loader.

Bootstrap class loader will load the .class file from lib folder(jrt.jar) and then by pass the request to extension class
loader, Extension class loader will load the .class file from ext folder(*.jar) and by pass the request to Application class
loader, It will load the .class file from environment variable into JVM memory.
Note :-
If all the class loaders are failed to load the .class file into JVM memory then we will get a Runtime exception i.e
java.lang.ClassNotFoundException.
*/

public class basicJVM
{
    public static void main(String[] args)
    {
        ClassLoader loader = basicJVM.class.getClassLoader();
        System.out.println("Super class of Application class loader:"+loader.getParent());
        System.out.println("basicJVM.class file will be loaded by:"+basicJVM.class.getClassLoader());

    }
}