
package com.mycompany.basicproblem1;


public class Operation {
    
    
    private int num1;
    private int num2;

    
    public void addNumber(int num1,int num2){
        
        int sum=num1+num2;
        
        System.out.println("Addition is "+sum);
       
    }
    
    public void substractNumber(int num1,int num2){
        int sub=num1-num2;
          System.out.println("Substration is "+sub);
    }
    
    public void  multiplicationNumber(int num1 ,int num2){
        int mul=num1*num2;
        System.out.println("Multiplication is "+mul);
    }
    
    public void divideNumber(int num1,int num2){
        double  div=num1/num2;
        System.out.println("Divide is "+div);
    }
    
    public void moduloNumber(int num1,int num2){
        int modulo=num1%num2;
        System.out.println("Modulo is "+modulo);
    }
    
    public void swapTHirdvariable(int num1,int num2){
        System.out.println("Before Swaping ");
        System.out.println("1st number "+num1);
        System.out.println("2nd number "+num2);
        int temp;
        temp=num1;
        num1=num2;
        num2=temp;
        
        System.out.println("After Swaping ");
        System.out.println("1st number "+num1);
        System.out.println("2nd number "+num2);
        
    }
    
    public void swapWithoutThird(int num1,int num2){
        
         System.out.println("Before Swaping ");
        System.out.println("1st number "+num1);
        System.out.println("2nd number "+num2);
       
        num1=num1+num2;
        num2=num1-num2;
        num1=num1-num2;
          System.out.println("After  Swaping ");
        System.out.println("1st number "+num1);
        System.out.println("2nd number "+num2);  
        
        
    }
    
    public void calculateSimpleintresest(double  principleammount ,int  rate,int time ){
        
        double  si= (principleammount*rate*time)/100;
        
        System.out.println("Simple Intrest is  "+si);
        
    }
    
    public void celciustoFehrenite(int celciues){
        int f=(celciues+273);
        
        System.out.println("Celcius to Fahrenite is "+f);
    }
    
    public double  getAreaCircle(double radius){
        double  area=(3.14*radius*radius);
        
        return area;
       
    }
    
    public double getareaofRectangle(int length,int breadth){
        double area=(length*breadth);
        return area;
    }
    
    public double getPerimeterofRectangle(int length,int breadth){
        double perimeter=(length+breadth);
        return perimeter;
    }
    
    
    public double getareaofTriangle(int base,int hiegth){
        double area=0.5*(base*hiegth);
        return area;
    }
  
    
}















package com.mycompany.basicproblem1;


public class BasicProblem1 {

    public static void main(String[] args) {
       
        Operation obj=new Operation();
        
        obj.addNumber(12, 23);
        obj.addNumber(1, 23);
        obj.addNumber(129, 23);
        obj.addNumber(12, 823);
        obj.addNumber(12, 203);
         
        System.out.println("===================================");
        
        obj.substractNumber(12, 23);
        obj.substractNumber(1, 23);
        obj.substractNumber(152, 232);
        obj.substractNumber(102, 243);
           
        System.out.println("===================================");        
        obj.calculateSimpleintresest(1000, 2, 12);
        obj.calculateSimpleintresest(1000000, 21, 1);
        obj.calculateSimpleintresest(1000, 2, 2);
        obj.calculateSimpleintresest(1238726, 23, 11);  
        
        System.out.println("===================================");        
        obj.celciustoFehrenite(12);
        obj.celciustoFehrenite(37);
        obj.celciustoFehrenite(2);
        obj.celciustoFehrenite(100);
        
        System.out.println("===================================");        
        obj.divideNumber(12, 2);
        obj.divideNumber(13, 14);
        obj.divideNumber(130, 2);
        obj.divideNumber(1234, 13);
           
        System.out.println("===================");
        
         double area1= obj.getAreaCircle(12);
         double area2= obj.getAreaCircle(4);
         double area3 =obj.getAreaCircle(19);
         double area4 =  obj.getAreaCircle(3);
        
         
         System.out.println("Area 1 is "+area1);
         System.out.println("Area 2 is "+area2);
         System.out.println("Area 3 is "+area3);
         System.out.println("Area 4 is "+area4);
               
         System.out.println("===================================");        
        
        double  perimeter1= obj.getPerimeterofRectangle(12, 24);
        double  perimeter2= obj.getPerimeterofRectangle(123, 29);
        double  perimeter3= obj.getPerimeterofRectangle(199, 4);
        double  perimeter4= obj.getPerimeterofRectangle(1, 24);
        
        
        System.out.println("Perimeter1 is "+perimeter1);
        System.out.println("Perimeter2 is "+perimeter2);
        System.out.println("Perimeter3 is "+perimeter3);
        System.out.println("Perimeter4 is "+perimeter4);

        System.out.println("===================================");        
                
        double  recarea1= obj.getareaofRectangle(12, 24);
        double  recarea2= obj.getareaofRectangle(123, 29);
        double  recarea3= obj.getareaofRectangle(199, 4);
        double  recarea4= obj.getareaofRectangle(1, 24);
        
        
        System.out.println("Area of Rectangle 1 is "+recarea1);
        System.out.println("Area of Rectangle 2 is "+recarea2);
        System.out.println("Area of Rectangle 3 is "+recarea3);
        System.out.println("Area of Rectangle 4 is "+recarea4);
        
        System.out.println("===================================");        
        double trianglearea1= obj.getareaofTriangle(12, 2);
        double trianglearea2= obj.getareaofTriangle(12, 290);
        double trianglearea3= obj.getareaofTriangle(102, 2);
        double trianglearea4= obj.getareaofTriangle(1, 2);
        
        System.out.println("Area of Triagle  1 is "+ trianglearea1);
        System.out.println("Area of Triagle 2 is "+ trianglearea2);
        System.out.println("Area of Triagle 3 is "+ trianglearea3);
        System.out.println("Area of Triagle 4 is "+ trianglearea4);
        
        System.out.println("===================================");        
        obj.swapTHirdvariable(12, 43);
        System.out.println("------------------");
        obj.swapTHirdvariable(1, 43);
        System.out.println("------------------");
        obj.swapTHirdvariable(3412, 4323);
        System.out.println("------------------");
        obj.swapTHirdvariable(1232, 4233);
        
        System.out.println("===================================");        
        obj.swapWithoutThird(12, 45);
        System.out.println("------------------");
        obj.swapWithoutThird(1234, 45);
        System.out.println("------------------");
        obj.swapWithoutThird(1211, 4548745);
        System.out.println("------------------");
        obj.swapWithoutThird(1243352, 34545);
        
        System.out.println("===================================");        
        
        
        
        
        
        
        
        
    }
}




//output    




--- exec:3.1.0:exec (default-cli) @ BasicProblem1 ---
Addition is 35
Addition is 24
Addition is 152
Addition is 835
Addition is 215
===================================
Substration is -11
Substration is -22
Substration is -80
Substration is -141
===================================
Simple Intrest is  240.0
Simple Intrest is  210000.0
Simple Intrest is  40.0
Simple Intrest is  3133976.78
===================================
Celcius to Fahrenite is 285
Celcius to Fahrenite is 310
Celcius to Fahrenite is 275
Celcius to Fahrenite is 373
===================================
Divide is 6.0
Divide is 0.0
Divide is 65.0
Divide is 94.0
===================
Area 1 is 452.15999999999997
Area 2 is 50.24
Area 3 is 1133.54
Area 4 is 28.259999999999998
===================================
Perimeter1 is 36.0
Perimeter2 is 152.0
Perimeter3 is 203.0
Perimeter4 is 25.0
===================================
Area of Rectangle 1 is 288.0
Area of Rectangle 2 is 3567.0
Area of Rectangle 3 is 796.0
Area of Rectangle 4 is 24.0
===================================
Area of Triagle  1 is 12.0
Area of Triagle 2 is 1740.0
Area of Triagle 3 is 102.0
Area of Triagle 4 is 1.0
===================================
Before Swaping 
1st number 12
2nd number 43
After Swaping 
1st number 43
2nd number 12
------------------
Before Swaping 
1st number 1
2nd number 43
After Swaping 
1st number 43
2nd number 1
------------------
Before Swaping 
1st number 3412
2nd number 4323
After Swaping 
1st number 4323
2nd number 3412
------------------
Before Swaping 
1st number 1232
2nd number 4233
After Swaping 
1st number 4233
2nd number 1232
===================================
Before Swaping 
1st number 12
2nd number 45
After  Swaping 
1st number 45
2nd number 12
------------------
Before Swaping 
1st number 1234
2nd number 45
After  Swaping 
1st number 45
2nd number 1234
------------------
Before Swaping 
1st number 1211
2nd number 4548745
After  Swaping 
1st number 4548745
2nd number 1211
------------------
Before Swaping 
1st number 1243352
2nd number 34545
After  Swaping 
1st number 34545
2nd number 1243352

===================================
------------------------------------------------------------------------
BUILD SUCCESS
------------------------------------------------------------------------
Total time:  2.627 s
Finished at: 2025-09-27T01:40:15+05:30
------------------------------------------------------------------------

