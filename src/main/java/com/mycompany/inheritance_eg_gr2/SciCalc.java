package com.mycompany.inheritance_eg_gr2;

/**
 *
 * @author Contributor
 */
public class SciCalc extends Standardcalc {
    public double multiplication(double x , double y){
        return x*y;
    }
    public double devide(double a , double b){
        if(b!=0){
        return a/b;
        }else{
         return 0;   
        }
    }
    
    public double exponent(double q , double w){
        double power =1;
        for (int i = 0; i <= w; i++) {
            power *=q;
        }
        return power;
    }
}
