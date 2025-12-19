package edu.mce.srinidhi.mobileshop.services;

import edu.mce.srinidhi.mobileshop.models.Mobile;
import edu.mce.srinidhi.mobileshop.repositories.MobileRepository;
import java.util.List;
import java.util.Scanner;

public class MobileService {
    private MobileRepository repo;
    private Scanner scan;

    public MobileService(){
        repo = new MobileRepository();
        scan = new Scanner(System.in);
    }

    public void readMobiles() {
        List<Mobile> mobiles = repo.readMobiles();
        System.out.printf("%-10s%-15s%-25s%-15s%-10s\n","id","brand","model","year_launched","price");
        for(Mobile mobile:mobiles)
            System.out.println(mobile);
    }

    public void createMobile(){
        Mobile mobile=new Mobile();;
        System.out.println("enter mobile brand:");mobile.setBrand(scan.nextLine());
        System.out.println("enter mobile model");mobile.setModel(scan.nextLine());
        System.out.println("enter mobile year launched");mobile.setYear_launched(scan.nextInt());scan.nextLine();
        System.out.println("enter mobile price");mobile.setPrice(scan.nextDouble());scan.nextLine();
        repo.createMobile(mobile);
        System.out.println("mobile created successfully");
    }

    public void updateMobile(){
        Mobile mobile = new Mobile();
        System.out.println("Enter Mobile Id to Update:");mobile.setId(scan.nextLong());scan.nextLine();
        System.out.println("Enter Updated Brand Value");mobile.setBrand(scan.nextLine());
        System.out.println("Enter Updated Mobile Model value:");mobile.setModel(scan.nextLine());
        System.out.println("Enter Updated Mobile Year Launched Value:");mobile.setYear_launched(scan.nextInt());scan.nextLine();
        System.out.println("Enter Updated Price value:");mobile.setPrice(scan.nextDouble());scan.nextLine();
        repo.updateMobile(mobile);
        System.out.println("Mobile Updated Successfully");
    }

    public void deleteMobile(){
        long id;
        System.out.println("Enter Mobile Id to delete:");id=scan.nextLong();scan.nextLine();
        repo.deleteMobile(id);
        System.out.println("Mobile Deleted Successfully");
    }

    public void readmobile() {
        long id;
        System.out.println("Enter Mobile Id:");id = scan.nextLong(); scan.nextLine();
        Mobile mobile = repo.readMobile(id);
        System.out.printf("%-10s%-15s%-20s%-15s%-15s\n","Id","Brand","Model","Year_launched","Price");
        System.out.println(mobile);
    }


}
