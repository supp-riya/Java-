import java.util.Scanner;
class task1{
    public static void main(String [] args){
        Scanner Sc=new Scanner(System.in);
        System.out.println("ENTER YOUR NAME");
        String s= Sc.nextLine();
        System.out.println("Enter your age");
        int age= Sc.nextInt();
        Sc.nextLine(); 
        System.out.println("ENTER YOUR PROFFESSION");
        String p= Sc.nextLine();
        System.out.println("NAME:\t"+s);
        System.out.println("PROFESSION:\t"+p);
        System.out.println("AGE:\t"+age);
        if (age<0){
            System.out.println("enter valid age");
        }
        else if(age>0&&age<1){
            System.out.println(s+"\tis a baby");
        }
        else if(age>+1&&age<=3){
            System.out.println(s+"\tis a toddler");
        }
        else if (age>3&&age<=12){
            System.out.println(s+"\tis a child");
        }
        else if(age>=13&&age<=19){
            System.out.println(s+"\tis a teenager");
        }
        else{
            System.out.println(s+"\tis an adult");
        }
        
    }
};