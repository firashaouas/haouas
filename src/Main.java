//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int cages;
        String name;
        Scanner s=new Scanner(System.in);
        do {
            System.out.println("donner le nom de zoo");
            name = s.nextLine();
            System.out.println("donne le nombre de cages ");
            cages = s.nextInt();
            s.nextLine();
        }while(name.isEmpty() || cages<0);
        ZooManagement z= new ZooManagement(name,cages);
        System.out.println(z.toString());
    }
}