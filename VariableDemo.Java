// 23. Use of Local & Instance variable  (VariableDemo.java)
public class VariableDemo {
    int instanceVar = 10;          // instance variable (belongs to object)

    void show() {
        int localVar = 20;         // local variable (exists only inside this method)
        System.out.println("Instance variable = " + instanceVar);
        System.out.println("Local variable    = " + localVar);
    }

    public static void main(String[] args) {
        VariableDemo obj1 = new VariableDemo();
        VariableDemo obj2 = new VariableDemo();
        obj2.instanceVar = 50;     // each object has its own copy
        obj1.show();
        obj2.show();
    }
}