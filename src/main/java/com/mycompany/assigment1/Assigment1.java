/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.assigment1;

/**
 *
 * @author netha
 */
public class Assigment1 {

 
 public static void main(String[] args) {

        while (true) {

            String choice = products.displaymainu();

            if (choice.equals("1")) {

                products.caputerproducts();
             }
            else if(choice.equals("2")){
                products.Seachproducts();
                
            }
            else if(choice.equals("3")){
                products.updateproduct();
              
              }
            else if(choice.equals("4")){
                products.deleteproduct();
              }
            else if(choice.equals("5")){
                products.report();
            }
            else{
                System.out.println(choice);
                break;
             }
                             


           }
 
      }
 }