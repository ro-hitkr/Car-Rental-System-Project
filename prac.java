
class car{
     private String name="rJ";
     private int id=121;
    public car(String name, int id){
        this.name = name;
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    public void display(){
        System.out.println("The name is "+ name + "and id is "+id);
    }
}
public class prac {
    public static void main(String[] args) {
    
        car c = new car("a", 1);
        /* System.out.println(c.id=1221); */
        c.display();
        car c1 = new car("ab", 2);
        c1.display();
        car c2 = new car("abc", 3);
        c2.display();
    }
}
