import java.util.*;

public class StackOperation {
    public static void main(String[] args) {
        Stack stk = new Stack();
        do{
                Scanner sc = new Scanner(System.in);
                System.out.println("1:INSERT ...");
                System.out.println("2:DELETE ...");
                System.out.println("3:DISPLAY ...");
                System.out.println("Enter Your Choice ....");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.println("Enter Value To Add ...");
                        int value = sc.nextInt();
                        stk.push(value);
                        break;
                    case 2 :
                        boolean b = stk.isEmpty();
                        if(b){
                            System.out.println("There is no data in Stack ....");
                        }else{
                            System.out.println("Removed Data is :-"+stk.pop());
                        }
                        break ;
                    case 3 :
                       Enumeration en = stk.elements();
                       while(en.hasMoreElements()){
                        System.out.println(en.nextElement());
                       }
                       break ;
                    case 4:
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Wrong Choice ...");
                }
        }while(true);

    }
    
}
