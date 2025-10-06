/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package canoyproblem2;

/**
 *
 * @author User
 */
   public class Mage extends Character {
    private int mana;

    public Mage(int mana, String name, int health) {
        super(name, 1, health, null); 
        this.mana = mana;
    }

    
    public int getMana() {
        return mana;
    }

   
    public void setMana(int mana) {
        this.mana = mana;
    }

   
    @Override
    public void attack() {
        if (getWeapon() == null) {
            throw new IllegalStateException("Mage cannot attack without a weapon.");
        }
        if (mana <= 0) {
            throw new IllegalStateException("Mage does not have enough mana to attack.");
        }
        mana -= 10;
        System.out.println(getName() + " attacks with " + getWeapon().getName() + "! Mana left: " + mana);
    }

    @Override
    public void defend() {
        if (mana <= 0) {
            throw new IllegalStateException("Mage does not have enough mana to defend.");
        }
        mana -= 5; 
        System.out.println(getName() + " casts a defensive spell! Mana left: " + mana);
    }

   
    @Override
    public String toString() {
        return ", weapon=" + (getWeapon() != null ? getWeapon().getName(): "None") +
                "Mage{" +
                "name='" + getName() + '\'' +
                ", level=" + getLevel() +
                ", health=" + getHealth() +
                ", mana=" + mana +
                '}';
    }
}


