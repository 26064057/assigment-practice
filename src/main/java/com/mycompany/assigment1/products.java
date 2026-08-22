/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assigment1;

/**
 *
 * @author netha
 */
import java.util.ArrayList;
import java.util.Scanner;
public class products {
    static Scanner input=new Scanner(System.in);
    static ArrayList<String>productcode=new ArrayList<>();
    static ArrayList<String>productname = new ArrayList<>();
    static String[]category ={"Desktop computer","Laptop","Tablet","Printer","Gaming Console"};
    static ArrayList<String>productcategory= new ArrayList<>();
    static String[]warranty = {"6 months","2 years "};
    static ArrayList<String>productwarranty = new ArrayList<>();
    static ArrayList<Integer>productprice = new ArrayList<>();
    static ArrayList<Integer>stocklevel = new ArrayList<>();
    static  ArrayList<String>supplier = new ArrayList<>();
     
    
    
    
    
    public static String displaymainu(){
      Scanner input =new Scanner(System.in);
      String A = "BRIGHT FUTURE TECHNOLOGIES APPLICATION";
      System.out. println(A);
      System.out.println("***********************************************************************************************");
      System.out.println("Enter (1) to launch or any other to exit");
      String B;
             B = input.nextLine();
              if (B.equals("1")){
             System.out.println("Please select one of the following menu items");
             System.out.println("(1) capture the new product");
             System.out.println("(2) Search for new product");
             System.out.println("(3) Update the product");
             System.out.println("(4) Delete the product");
             System.out.println("(5) print report");
             System.out.println("(6) Exist application");
              String c = input.nextLine();
              return c;
             } 
                  
    
     return "HAVE A GREAT DAY";
       }  
    
    
  
      
    public static void caputerproducts(){
     
        
     System.out.println("CAPTURE A NEW PRODUCT");
     System.out.println("**********************************************");
     System.out.print("Enter the product code: ");
     String code = input.nextLine();
     productcode.add(code);
     System.out.print("Enter the name of the product: ");
     String name = input.nextLine();
     productname.add(name);
         
     System.out.println("Select the product caterory:\nDesktop Computer-1\nLaptop-2\nTablet-3\nPrinter-4\nGaming Console-5 ");
     System.out.print("\n\nProduct Category >> ");
     String choice = input.nextLine();
          
     
     switch(choice){
         case "1":
             productcategory.add(category[0]);
             break;
         case "2":
             productcategory.add(category[1]);
             break;
         case "3":
             productcategory.add(category[2]);
             break;
         case "4":
             productcategory.add(category[3]);
             break;
         case "5":
              productcategory.add(category[4]);
        }
           
     if(!choice.equals("1")&&!choice.equals("2")&&!choice.equals("3")&&!choice.equals("4")&&!choice.equals("5")){
         while(true){//while loop for re entering the correct category
             System.out.print("\nRE-ENTER THE VALID PRODUCT CATEGORY!!!!!");
             System.out.println("Select the product caterory:\nDesktop Computer-1\nLaptop-2\nTablet-3\nPrinter-4\nGaming Console-5 ");
             System.out.print("\n\nProduct Category >> ");
             String choice2= input.nextLine();
             switch(choice2){
                 case "1":
                     productcategory.add(category[0]);
                     break;
                 case "2":
                     productcategory.add(category[1]);
                     break;
                 case "3":
                     productcategory.add(category[2]);
                     break;
                 case "4":
                     productcategory.add(category[3]);
                     break;
                 case "5":
                     productcategory.add(category[4]);
                }
             if(choice2.equals("1")||choice2.equals("2")||choice2.equals("3")||choice2.equals("4")||choice2.equals("5")){
                 break;
                 
                 }
             }
         
         }     
           
            
      System.out.print("Indicate the warranty. Enter (1) for 6 months or any key for 2 years. ");
      String B = input.nextLine();
      if(B.equals("1")){
             productwarranty.add(warranty[0]);
        }else{productwarranty.add(warranty[1]);}
                
     System.out.print("Enter the price "+productname.get(productname.size()-1)+" >> ");
     int price =input.nextInt();
     productprice.add(price);
     input.nextLine();//clearing the remains;
     System.out.print("Enter the stock level for "+productname.get(productname.size()-1)+" >> ");
     int level =input.nextInt();
     stocklevel.add(level);
     input.nextLine();//clearing the remains;
     System.out.print("Enter the supplier for "+productname.get(productname.size()-1)+" >> ");
     String supp = input.nextLine();
     supplier.add(supp);
     System.out.println("Product details has been saved successfully!!!");   
     
    }   
    
    
    
 
 
 
 
 
 
   public static void Seachproducts(){
    
         System.out.print("Please enter the product code to search: ");
         String A =input.nextLine();
         System.out.println("*******************************************************************************************************************************");
         System.out.println("PRODUCT SEARCH RESULTS");
         System.out.println("*******************************************************************************************************************************");
         int k =productcode.size();
         int i=0;
         boolean found = false;
         while(i<k){
             if(A.equals(productcode.get(i))){
                 System.out.println("PRODUCT CODE: "+productcode.get(i));
                 System.out.println("PRODUCT NAME: "+productname.get(i));
                 System.out.println("PRODUCT WARRANTY: "+productwarranty.get(i) );
                 System.out.println("PRODUCT CATEGORY: "+productcategory.get(i));
                 System.out.println("PRODUCT PRICE: R "+productprice.get(i));
                 System.out.println("PRODUCT STOCK LEVELS: "+stocklevel.get(i));
                 System.out.println("PRODUCT SUPPLIER: "+supplier.get(i));
                 System.out.println("***************************************************************************************************************************");
                 found = true;
                 break;
                 
                 }
                 
             i++;
             }
         if(!found){
             System.out.println("The product cannot be located. Invalid product ");
             }
          
       
    }
     
     
 
 
 public static void deleteproduct(){
     System.out.print("Enter the code of the product to delete: ");
     String A =input.nextLine();
     
     
     
     boolean found = false;
     int k=productcode.size();
     int i =0;
     while(i<k){
          if(A.equals(productcode.get(i))){
             System.out.println("PRODUCT FOUND");
             System.out.println("*************************************************************************************************************************");
             
             System.out.print("ARE YOU SURE YOU WANT TO DELETE THE PRODUCT (Y/N): ");
             String b =input.nextLine();   
             if(b.equals("Y")||b.equals("y")){
              productcode.remove(i);
              productname.remove(i);
              productcategory.remove(i);
              productwarranty.remove(i);
              productprice.remove(i);
              stocklevel.remove(i);
              supplier.remove(i);
              System.out.println("Product successfully deleted:");
              System.out.println("***************************************************************************************************************************");
             }
           found =true;
           break;
         }
     i++;
     
     }
   
     if(!found){
     
         System.out.println("Produc not found. INVALID product");
     System.out.println("**********************************************************************************************************************************");
     }
 }
 
 
 
 
 
 
 
 public static void updateproduct(){
     System.out.println("Please enter the prroduct code  to update: ");
     String A =input.nextLine();
     int k=productcode.size();
     int i=0;
     boolean found = false;
     while(i<k){
         if(A.equals(productcode.get(i))){
               System.out.println("PRODUCT FOUND");
               System.out.println("***********************************************************************************************************************************");
               System.out.print("Upadate the warranty? (y) Yes, (n) No: ");
               String B=input.nextLine();
               if(B.equals("y")||B.equals("Y")){
                   System.out.print("Enter (1) for 6 months or any onther key for 2 years ");
                   String choice=input.nextLine();
                   if(choice.equals(("1"))){
                        productwarranty.set(i,warranty[0]);                      
                        } else{productwarranty.set(i,warranty[1]);} 
                 }
             System.out.print("Update the prodcut price? y (yes),(n) no: ");
             String R =input.nextLine();
             if(R.equals("y")||R.equals("Y")){
                 System.out.print("Enter the new price for "+productname.get(i)+" >> ");
                 int M = input.nextInt();
                 productprice.set(i, M);
                 input.nextLine();
                 }
             System.out.print("Update the stock level? (y) yes, (n) no: ");
             String v =input.nextLine();
             if(v.equals("y")||v.equals("Y")){
                 System.out.print("Enter the new stock level for"+productname.get(i)+" >> ");
                 int L = input.nextInt();
                 stocklevel.set(i,L);
                  }
             System.out.println("Product details have been successfull updated");
             System.out.println("*************************************************************************************************************************************");
             found=true;
             break;
              } 
      
          i++;
          }
     
     if(!found){
         System.out.println("Product not found. Invalid product");
         System.out.println("*******************************************************************************************************************************************");
          }
 
 }
 
 
 
 
 
 

 public static void report(){
     ReportdData a =new ReportdData();
     int i=0;
     int k =productcode.size();
     double totalvalue=0;
       System.out.println("PRODUCT REPORT");
       System.out.println("==============================================================================================================================================================");
     while(i<k){
         a.setProductcategory(productcategory.get(i));
         a.setProductcode(productcode.get(i));
         a.setProductname(productname.get(i));
         a.setProductprice(productprice.get(i));
         a.setProductwarranty(productwarranty.get(i));
         a.setStocklevel(stocklevel.get(i));
         a.setsupplier(supplier.get(i));
         int product =i+1;
       
         System.out.println("PRODUCT "+product);
         System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------");
         System.out.println("PRODUCT CODE >>  "+a.getProductcode());
         System.out.println("PRODUCT NAME >>   "+a.getProductname());
         System.out.println("PRODUCT CATEGORY >> "+a.getProductcategory());
         System.out.println("PRODUCT WARRANTY >> "+a.getProductwarranty());
         System.out.println("PRODUCT PRICE >> "+a.getProductprice());
         System.out.println("PRODUCT LEVEL >> "+a.getStocklevel());
         System.out.println("PRODUCT SUPPLIER >> "+a.getsupplier());
       
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        totalvalue =totalvalue+ a.getProductprice();
        i++;
          }
      System.out.println("======================================================================================================================================================================");
      
      System.out.println("TOTAL PRODUCT COUNT: "+k);
      System.out.println("Total product value: R "+ totalvalue);
      double average = totalvalue/k;
      System.out.println("AVERAGE PRODUCT VALUE: R "+average);
 
      System.out.println("========================================================================================================================================================================="); 
      }
 
 
 
 
 
 
 
 
 
 
 }



