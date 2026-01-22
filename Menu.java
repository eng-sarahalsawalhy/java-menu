import java.util.*;
class Menu {
    public static void main(String[] args) {
        String[] Dishes = {"pizza", "chicken wings", "pasta", "chicken tenders", "fries", "burger", "salad"};
        double[] Prices = {160, 75, 100, 80, 55, 110, 60};
        Scanner a = new Scanner(System.in);
        System.out.println("\nMenu:");
        for (int k=0;k< Dishes.length;k++){
            System.out.println((k+1)+"-"+Dishes[k] +"-"+Prices[k]);
        }

        System.out.println("enter the dish of ur choice,u can only choose 5 :");
        System.out.println("enter 'no' if u want to finish ur order.");
        int i, j;
        double total = 0;

        for (i = 0; i <= 4; i++) {
            String choice = a.nextLine();
            if (choice.equals("no")) {
                break;

            }
            boolean found = false;
            for (j = 0; j < Dishes.length; j++) {
                if (Dishes[j].equalsIgnoreCase(choice)) {
                        total += Prices[j];
                        found = true;
                        break;
                }
            }
            if (!found) {
                System.out.println("sorry!,item not found.");
                break;
            }
        }
        System.out.println("the total price for ur meal is"+total);
        if (total>=200){
            total=total*0.95;
            System.out.println("ur total price after the discount : "+total);
        }
        a.close();
    }
}

//another way
//import java.util.*;
//class Main{
//    public static void main(String[] args) {
//        String[] Dishes={"pizza","burger","fries","pasta","salad","ckn wings","meat","roasted","strips","rice"};
//        double[] Prices={180,120,60,80,50,30,160,30,110,20};
//        Scanner a=new Scanner(System.in);
//        System.out.println("\nMenue:");
//        for (int k=0;k<=9;k++){
//            System.out.println((k+1)+"-"+Dishes[k]+"-"+Prices[k]+"$");
//        }
//        int num=0;
//        double price=0;
//        String d;
//        int i,j;
//
//        for (i=0;i<=19;i++){
//            if (num<5){
//                System.out.println("enter dish,no for none: ");
//                d=a.next();
//                if(d.equals("no")){
//                    break;
//                }
//                else {
//                    for (j=0;j<10;j++){
//                        if(d.equals(Dishes[j])){
//                            break;
//                        }
//                    }
//                    if (j<10){
//                        price=price+Prices[j];
//                        num++;
//                    }
//                    else {
//                        System.out.println("Sorry,dish isn't available!");
//                    }
//                }
//            }
//            else {
//                break;
//            }
//        }
//        if (price>=200){
//            price=price *0.95;
//        }
//        System.out.println("your total bill has "+num+" dishes and ur total is "+price);
//    }
//}





