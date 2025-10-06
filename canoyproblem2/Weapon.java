/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package canoyproblem2;

/**
 *
 * @author User
 */
public class Weapon {
   private int damage;
   private int range;
   private String type;
   
   public Weapon(int damage, int range, String type){
       this.damage = damage;
       this.range = range;
       this.type = type;
   }
   
   public int getDamage() {
       return damage;
   }
   
   public int getRange() {
       return range;
   }
   
   public  String getType() {
       return type;
   }
   
   public void setDamage(int damage) {
       this.damage = damage;
   }
   
   public void setRange(int range) {
       this.range = range;
   }
   
   public void setType(String type) {
       this.type = type;
   }
   
    @Override
    public String toString() {
        return "Weapon{" +
                "damage=" + damage +
                ", range=" + range +
                ",  type='" + type + '\'' +
                '}';
    }
    
    public static void main(String[] args) {
        Weapon sword = new Weapon(50, 5, "Sword");
        System.out.println(sword);
        
        sword.setDamage(60);
        sword.setRange(6);
        sword.setType("Longsword");
        System.out.println(sword);
       
    }

    String getName() {
        return null;
    }
}
    
 




