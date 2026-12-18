package oops; // package declaration

public class Player { // parent class for a game player
 String name ; // player name
 int health ; // player health value
int kills ; // player kill count
   public Player(String name , int health ,int kills ){ // constructor for Player
    this.name = name ; // assigning name
    this.health= health; // assigning health
    System.out.println("this line is from the constructor"); // constructor message
    System.out.println(" this is player info NAME : -- " + name +" ---  and health is : "  + health + " ---kills by the ----" +name + "--- are--- " + kills); // printing player stats
   }
    public void shoot(){ // method for shooting action
    System.out.println("the player is firing the bullets "); // prints shooting message
   }
 }
interface Powerups { // interface with powerup abilities
 void Defaultwall(); // abstract method to place wall

 default void review (){ // defult method with body in interface
  System.out.println("The player is reviewing player B"); // prints review message
 }

}
class Proplayer extends Player implements Powerups { // child class extending Player and implementing Powerups

 public Proplayer (String name ,int health,int kills  ){ // child constructor
  super(name,health,kills ); // calling parent Player constructor

 }
 public static void main (String [] args ){ // main methd where program starts
  Proplayer obj = new Proplayer("rutu",100,18); // creating Proplayer object
  obj.Defaultwall(); // calling overridden Defaultwall()
  obj.shoot(); // calling inherited shoot() method from Player
  obj.review(); // calling default review() method from Powerups interface
  //obj.Proplayer;
 }
 @Override // implementing abstract method from Powerups
 public void Defaultwall(){
  System.out.println("Default Gloo Wall is placed! 🛡️"); // prints gloo wall message
 }

}

/*
 * Summary: This file practices inheritance and interfaces using a game player theme.
 * Player has name, health, kills, a constructor and shoot(), while Powerups adds Defaultwall() and review().
 * Proplayer extends Player and implements Powerups, passing stats up with super().
 * In main, we create obj and call methods from the child, parent and interface together.
 */