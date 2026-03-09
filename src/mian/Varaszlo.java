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
	private int xp;
	private int hp;
	private int spellPoint;
	private String faj;
	private String nev;

	public Varaszlo(int xp, int hp, String faj, String nev) {
		this.xp = xp >= 0 ? xp : 0;
		this.hp = hp > 0 ? hp : 1;
		this.spellPoint = 10*((this.xp/100)+1);
		this.faj = (faj.isBlank()||faj.isEmpty())? faj : "ember";
		this.nev = (nev.isBlank()||nev.isEmpty())? nev : "Jhonn "+this.faj;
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

	public String getNev() {
		return nev;
	}
	
	public boolean egyenloNev(Varaszlo masik){
		return this.nev.toLowerCase().equals(masik.nev.toLowerCase());
	}
	public boolean egyenloFaj(Varaszlo masik){
		return this.faj.toLowerCase().equals(masik.faj.toLowerCase());
	}
	public boolean egyenloHp(Varaszlo masik){
		return this.hp == masik.hp;
	}
	public boolean egyenloSpellPoint(Varaszlo masik){
		return this.spellPoint == masik.spellPoint;
	}
	public boolean egyenloXp(Varaszlo masik){
		return this.xp == masik.xp;
	}
	
	public boolean egyenlo(Varaszlo masik){
		return (
			this.egyenloFaj(masik)&&
			this.egyenloNev(masik)&&
			this.egyenloXp(masik)
		);
	}
	
	public String allapot(){
		return "Varázsló:{"+this.nev+";"+this.faj+";"+this.hp+";"+this.xp+";"+this.spellPoint+"}";
	}
}
