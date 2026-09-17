/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mathmaxmorenumbers;

/**
 *
 * @author Contributor
 */
public class MathMAXmoreNUMBERS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         int x = 40;
        int y = 60;
        int z = 75;
        int a = 1000;
        //Find the maximum among three values using max() function
        System.out.println(Math.max(a,(Math.max(z, Math.max(x,y)))));
        System.out.println(Math.max(a,(Math.max(x,z))));

        
        double q = 15.68;
        double w = -37.47;
        System.out.println(Math.max(q, w));
        
        
        
    }
    
}
