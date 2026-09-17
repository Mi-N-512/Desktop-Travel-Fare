/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novrevq2;

import javax.swing.JOptionPane;

/**
 *
 * @author Contributor
 */
public class NovRevQ2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String depart = JOptionPane.showInputDialog("Please enter your departure point.");
        
      String destination = JOptionPane.showInputDialog("Please enter your destination.");
          
        int distance = Integer.parseInt(JOptionPane.showInputDialog("Please enter the total distance."));
        JOptionPane.showMessageDialog(null,"Please use a capital letter when entering your class");
        String cla = JOptionPane.showInputDialog("Please enter your class that you will be travaling in.");
      
        
        if (cla == "First") {
            System.out.println("************************");
             System.out.println("");
            System.out.println("Departure destination :" + depart);
             System.out.println("");
            System.out.println("Destination location :" +destination);
             System.out.println("");
            System.out.println("Total distance :" +distance);
             System.out.println("");
            System.out.println("class : First");
             System.out.println("");
            System.out.println("Price R" + (distance * 12.50 ));
             System.out.println("");
            System.out.println("************************");
        } else if (cla == "Second") {
             System.out.println("************************");
              System.out.println("");
             System.out.println("Departure destination :" +depart);
              System.out.println("");
            System.out.println("Destination location :" +destination);
             System.out.println("");
            System.out.println("Total distance :" +distance);
             System.out.println("");
            System.out.println("class : Second");
             System.out.println("");
            System.out.println("Price R" + (distance * 8.50 ));
             System.out.println("");
                    System.out.println("************************");
        } else {
             System.out.println("************************");
              System.out.println("");
             System.out.println("Departure destination :" +depart);
             System.out.println("");
            System.out.println("Destination location :" +destination);
             System.out.println("");
            System.out.println("Total distance :" +distance);
             System.out.println("");
            System.out.println("class : First");
             System.out.println("");
            System.out.println("Price R" + (distance *12.50));
             System.out.println("");
            System.out.println("************************");
     
        }
        
        System.out.println("Tank you for using TravelStore.");
 {
     
        }
        
        
        
        
        
        
        
        
    }
    
}
