package com.mycompany.inheritance_eg_gr2;

/**
 *
 * @author Contributor
 */
public class Inheritance_Eg_gr2 {

    public static void main(String[] args) {
       Test_calc testin = new Test_calc();//instantiate the class
       SciCalc sci = new SciCalc();
       
        System.out.println(sci.add(5, 6));//add is not in the SciCalc class but rahter in the Standadrd class
       System.out.println(sci.devide(5, 6));
       System.out.println(sci.exponent(5, 6));
       System.out.println(sci.multiplication(5, 6));
       System.out.println(sci.subtract(5, 6));
       
       
       
       testin.num = 5;
       int[] nums = {4, 8 ,12 , 41 ,105};
       testin.displayArray(nums);
       
       
    }
}
