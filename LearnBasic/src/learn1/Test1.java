package learn1;

public class Test1 {
    public static void main(String[] args) {
//        Dog dog = new Dog("aa",6);
//        System.out.println("the name of my dog is "+dog.getName());
//        System.out.println("the state my dog comes from is "+dog.getState());
//        Long l = 400l;
//        System.out.println(l instanceof Long);
//
//        // while
//        int i = 0;
//        while(i < 10){
//            System.out.print(i);
//            System.out.print(" ");
//            i++;
//        }
//        System.out.println();
//        // do while
//        int j = 0;
//        do {
//            System.out.print("j: ");
//            System.out.print(j);
//            j++;
//        }while (j<0);
//        System.out.println();
//        // for
//        for (int k = 0; k < 10; k++) {
//            System.out.print(k);
//            System.out.print(" ");
//        }
//        System.out.println();
//        //增强for
//        int [] arr = {1,2,3};
//        for (int i1 :arr) {
//            System.out.print(i1);
//            System.out.print(" ");
//
//        }

        Cake c1 = new Cake(1);
        Cake c2 = new Cake(2);
        Cake c3 = new Cake(3);

//        c2 = c3 = null;
        System.gc(); //调用Java垃圾收集器

        // private， default，protected，public


    }

}

// learn class
class Dog{
    public Dog(String name, Integer age){
        this.name = name;
        this.age = age;
    }
    static String state = "malaysia";
    String name;
    Integer age;
    String getName(){
        return name;
    }
    Integer getAge(){
        return age;
    }

    String getState() {
        return state;
    }
}



class Cake extends Object {
    private int id;
    public Cake(int id) {
        this.id = id;
        System.out.println("Cake Object " + id + "is created");
    }

    protected void finalize() throws java.lang.Throwable {
        super.finalize();
        System.out.println("Cake Object " + id + "is disposed");
    }
}




