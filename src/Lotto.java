import java.util.ArrayList;
import java.util.TreeSet;

public class Lotto{

    public static void Ziehung (){
        TreeSet<Integer> set = new TreeSet<>();
        while (set.size () <6)
            set.add ((int) (Math.random() *49) +1);
        System.out.println("Die Zahlen sind: ");
        for (Integer i : set)
            System.out.println(i + " ");
        System.out.println();
    }
    public static void main (String[] args){
        Ziehung();

    }
}