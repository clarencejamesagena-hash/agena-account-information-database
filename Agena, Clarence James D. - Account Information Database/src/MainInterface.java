//Clarence James D. Agena - BSIT 2105

import java.util.Scanner;
import java.util.ArrayList;

import InfoData.Profiler;


public class MainInterface {
    AccDatabase fs;
    MainInterface(){
        fs = new AccDatabase();
        AccountInfo = fs.readFile();
    }

    public void run(){
    while(true){
        switch(menu()){
            case 1:
                Insert();
            break;
            case 2:
                update();
            break;
            case 3:
                display();
            break;
            case 4:
                delete();
            break;
            case 5:
            System.out.print("Thank you");
                System.exit(0);
            }
            fs.UpdateFile(AccountInfo);
        }
    }

    private void Insert(){
        try{
        System.out.println("\n1. Facebook 2.Instagram 3.Twitter");
        System.out.print("Input Social Media Type: "); 
        int t = Integer.parseInt(sc.nextLine());
        System.out.print("Input Username: ");
        String u = sc.nextLine();
        System.out.print("Input Password: ");
        String p = sc.nextLine();
        System.out.println("============================================");
        System.out.println("Numbers Only");
        System.out.print("Input Social ID/Tag: ");
        double s = Double.parseDouble(sc.nextLine());
        Profiler Profiler = new Profiler(t, u, p, s);
        AccountInfo.add(Profiler);
        }catch(Exception e){
            System.out.println("Please Try Again");
        }
    }

    private void update(){
        try{
        display(); 
        System.out.print("Enter Profile Index: ");
        int index = Integer.parseInt(sc.nextLine());
        Profiler Profiler = AccountInfo.get(index);
        System.out.println("\n1. Facebook 2.Instagram 3.Twitter");
        System.out.print("Input New Social Media Type: ");
        int t = Integer.parseInt(sc.nextLine());
        System.out.print("Input New Username: ");
        String u = sc.nextLine();
        System.out.print("Input New Password: ");
        String p = sc.nextLine();
        System.out.println("============================================");
        System.out.print("Input New Soical ID/Tag ");
        double s = Double.parseDouble(sc.nextLine());

        Profiler.InputSocialMediaType(t);
        Profiler.InputUsername(u);
        Profiler.InputPassword(p);
        Profiler.InputSocialID(s);

        AccountInfo.set(index, Profiler);
        System.out.println("The Profile has been updated");


        }catch(Exception e){
        System.out.println("Please Try Again");
        }

    }

    private void display(){
        int index = 0;
            System.out.println("============================================");
            System.out.println("Social Media Numbers: 1. Facebook 2.Instagram 3.Twitter");
            System.out.println("============================================");
            System.out.println("Index | SMN | Username | Password | SMN");
        for(Profiler Profiler : AccountInfo){ 
            System.out.print("[" + index ++ + "]: " );
            Profiler.information();      
        }
            System.out.println("-------------------------");
            System.out.println("End of List");
    }

    private void delete(){
        try{
        display();
        System.out.print("Enter Profile Index ");
        int index = Integer.parseInt(sc.nextLine());
        AccountInfo.remove(index);
        System.out.println(" Profile Removed from System");


        }catch(Exception e){
        System.out.println("No Records to Delete");
        }
    }

    private int menu(){
    System.out.println("=======================");
    System.out.println("Account Information Database");
    System.out.println("By Clarence Agena - BSIT 2105");
    System.out.println("=======================");
    System.out.println("1.Insert Social Profile");
    System.out.println("2.Update Social Profile");
    System.out.println("3.Display Social Profile");
    System.out.println("4.Delete Social Profile");
    System.out.println("5.Exit and Save");
    System.out.println("-----------------------------");
    System.out.print("Select Option: ");
    return Integer.parseInt(sc.nextLine());
    }
    Scanner sc = new Scanner(System.in);
    ArrayList<Profiler> AccountInfo = new ArrayList<>();
}
