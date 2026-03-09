/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mian;
import mian.Varaszlo;
/**
 *
 * @author HarasztiMihály(SZF_N
 */
public class VarazsloTeszt {
	
	public static void main() {
		varaszloEgyenlosegTeszt();
	}
	
	public static void varaszloEgyenlosegTeszt(){
		Varaszlo v1 = new Varaszlo(110, 15, "Ember", "Rémusz Sniccel");
		Varaszlo v2 = new Varaszlo(110, 15, "Ember", "Rémusz Sniccel");
		haHiba(v1.egyenlo(v2), "Hiba\n");
		haHiba(v1.egyenloFaj(v2), "Hiba\n");
		haHiba(v1.egyenloNev(v2), "Hiba\n");
		haHiba(v1.egyenloHp(v2), "Hiba\n");
		haHiba(v1.egyenloSpellPoint(v2), "Hiba\n");
		System.out.println("Minden Egyenlőség teszt lefutott!");
	}
	
	public static void haHiba(boolean state, String text){
		if(!state){
			System.err.printf(text);
		}
	}
}
