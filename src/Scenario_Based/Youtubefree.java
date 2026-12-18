package Scenario_Based; // package folder name
 class Youtubefree { // parent class for free youtube

     public void watch(){ // parent method showing ads
         System.out.println("the add is running "); // prints ad running message
     }
 }


     class Watch extends Youtubefree { // child class Watch extending Youtubefree

     @Override // marks overridden method from parent class

         public void watch(){ // child version of watch method
         System.out.println("the video is playing in the 4k "); // prints 4k video message
     }
     }

      // main class to test watch method
      class Done {//

     public static void main (String [] args ){ // program starts from main

         Watch obj = new Watch () ; // creating objct of Watch class

         obj.watch(); // calling overridden watch method
     }

     }

/*
 * Summary: This file is an example of method overriding using YouTube.
 * Watch extends Youtubefree and replaces the watch methd to play 4k video.
 * In main, we create a Watch object and call watch(),
 * so the child class output gets printed instead of the ad.
 */