/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mian;

/**
 *
 * @author HarasztiMihály(SZF_N
 */
public class Varaszlo {
	int xp;
	int hp;
	int spellPoint;
	String faj;

	public Varaszlo(int xp, int hp, String faj) {
		this.xp = xp >= 0 ? xp : 0;
		this.hp = hp > 0 ? hp : 1;
		this.spellPoint = 10*((this.xp/100)+1);
		this.faj = (faj.isBlank()||faj.isEmpty())? faj : "ember";
	}

	public String getFaj() {
		return faj;
	}

	public int getHp() {
		return hp;
	}

	public int getSpellPoint() {
		return spellPoint;
	}

	public int getXp() {
		return xp;
	}
	
	
	
	
}
