package edu.mce.srinidhi.mobileshop.services;

import edu.mce.srinidhi.mobileshop.models.Mobile;
import edu.mce.srinidhi.mobileshop.repositories.MobileRepository;
import edu.mce.srinidhi.mobileshop.utils.BrandFilter;
import edu.mce.srinidhi.mobileshop.utils.PriceFilter;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Scanner;

public class StreamServices {
    private MobileRepository repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public StreamServices(){
        repo= new MobileRepository();
        scan= new Scanner(System.in);
        mobiles= repo.readMobiles();
    }

    public void showAlMobiles(){
        for(int index=0;index<mobiles.size();index++)
            System.out.println(mobiles.get(index));

        /*for(Mobile mobile:mobiles)
            System.out.println(mobile);

        mobiles.forEach((mobile) ->System.out.println*/
    }

    public void filterMobilesByBrand(){
        String brand;
        System.out.println("Enter Brand to filter");
        brand = scan.nextLine();

        mobiles.removeIf(new BrandFilter(brand));
    }

    public void filterMobileByPrice(){
        double price;
        System.out.println("enter t price to filter");
        price = scan.nextDouble();scan.nextLine();

        mobiles.removeIf(new PriceFilter(price));
    }

    public void filterMobilesByBrandAndPrice(){
        String brand;
        double price;

        System.out.println("enter brand to filter");
        brand= scan.nextLine();
        System.out.println("enter price to filter");
        price= scan.nextDouble();scan.nextLine();

        mobiles.stream()
                .filter((Mobile mobile)-> mobile.getPrice()>price)
                .filter((Mobile mobile)-> mobile.getBrand().equals(brand))
                .forEach(System.out::println);

    }
}
