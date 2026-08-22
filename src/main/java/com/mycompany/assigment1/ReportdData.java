/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assigment1;

/**
 *
 * @author netha
 */
public class ReportdData {
    private String productcode;
    private String productname;
    private String productcategory;
    private String productwarranty;
    private int productprice;
    private int stocklevel;
    private String supplier;
    
    
    //setter;
    public void setProductcode(String productcode){
        this.productcode=productcode;
    }
 
    public void setProductname(String productname){
        this.productname=productname;
    }
    public void setProductcategory(String productcategory){
        this.productcategory=productcategory;
    }
    public void setProductwarranty(String productwarranty){
        this.productwarranty=productwarranty;
    }
    public void setProductprice(int productprice){
        this.productprice=productprice;
    }
    public void setStocklevel(int stocklevel){
        this.stocklevel=stocklevel;
    } 
  public void setsupplier(String supplier){
      this.supplier=supplier;
  }
  
  
  
    //Get the methods
  public String getProductcode(){
      return productcode;
  }
  public String getProductname(){
      return productname;
  } 
  public String getProductcategory(){
      return productcategory;
  }
  public  String getProductwarranty(){
      return productwarranty;
  }
  public int getProductprice(){
      return productprice;
  }
 public int getStocklevel(){
     return stocklevel;
 } 
 public String getsupplier(){
     return supplier;
 }
 
    
}
