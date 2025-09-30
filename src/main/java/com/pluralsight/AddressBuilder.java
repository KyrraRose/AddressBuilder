package com.pluralsight;

import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        //scanner!
        Scanner scanner = new Scanner(System.in);

        //welcome!
        System.out.print("Thank you for your order to the Nook Store!\nPlease enter the items below.\nFull Name: ");
        String fullName = scanner.nextLine().trim();

        //billing
        System.out.print("Please enter your billing address.\nBilling Street: ");
        String streetBill = scanner.nextLine().trim();

        System.out.print("Billing City: ");
        String cityBill = scanner.nextLine().trim();

        System.out.print("Billing State: ");
        String stateBill = scanner.nextLine().trim();

        System.out.print("Billing Zipcode: ");
        String zipBill = scanner.nextLine().trim();

        //Shipping
        System.out.print("Now to answer the shipping address!\nShipping Street: ");
        String streetShip = scanner.nextLine().trim();

        System.out.print("Shipping City: ");
        String cityShip = scanner.nextLine().trim();

        System.out.print("Shipping State: ");
        String stateShip = scanner.nextLine().trim();

        System.out.print("Shipping Zipcode: ");
        String zipShip = scanner.nextLine().trim();


        //print the results
        String billingAddress = addBuildBill(streetBill,cityBill,stateBill,zipBill);
        String shippingAddress = addBuildShip(streetShip,cityShip,stateShip,zipShip);
        System.out.printf("\nFull Name: %s\n\nBilling Address:\n%s\n\nShipping Address:\n%s",fullName,billingAddress,shippingAddress);


    }
    public static String addBuildBill(String streetBill, String cityBill, String stateBill, String zipBill){
        //stringbuilder!
        StringBuilder billing = new StringBuilder();

        billing.append(streetBill+"\n");
        billing.append(cityBill+", ");
        billing.append(stateBill+" ");
        billing.append(zipBill);

        return billing.toString();
    }
    public static String addBuildShip(String streetShip, String cityShip, String stateShip, String zipShip){
        StringBuilder shipping = new StringBuilder();

        shipping.append(streetShip+"\n");
        shipping.append(cityShip+", ");
        shipping.append(stateShip+" ");
        shipping.append(zipShip);

        return shipping.toString();
    }
}
