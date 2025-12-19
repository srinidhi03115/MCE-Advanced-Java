package edu.mce.srinidhi.mobileshop;


import edu.mce.srinidhi.mobileshop.services.MobileService;
import java.util.Scanner;
import edu.mce.srinidhi.mobileshop.services.StreamServices;

public class Main {
    static void main() {
       /* MobileService Service = new MobileService();
        Scanner scan=new Scanner(System.isaman);
        int choice =0;
        while(choice!=6){
            System.out.println("1.create,2.read all,3.update,4.delete,5.read one,6,exit. enter your choice:");
            choice=scan.nextInt();scan.nextLine();
            switch(choice){
                case 1:Service.createMobile();break;
                case 2:Service.readMobiles();break;
                case 3:Service.updateMobile();break;
                case 4:Service.deleteMobile();break;
                case 5:Service.readmobile();break;
                default:
                    choice=6;
            }
        }
        System.out.println("exit");*/

StreamServices ss=new StreamServices();
//ss.filterMobilesByBrand();
//ss.filterMobileByPrice();
ss.filterMobilesByBrandAndPrice();
ss.showAlMobiles();


    }
}
