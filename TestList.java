package com.list;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class TestList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Personne> personnes=new ArrayList<>(5);
		personnes.add(new Personne("lilly",30));
		personnes.add(new Personne("ameena",8));
		personnes.add(new Personne("Rose",15));
		personnes.add(new Personne("Leona",30));
		personnes.add(new Personne("Lamyae",22));
		System.out.println("List : "+personnes);
		Collections.sort(personnes);
		System.out.println("Liste apres trie par ordere croissant : "+personnes);
		System.out.println(personnes.contains(new Personne("ameena", 8)));
		personnes.remove(0);
		System.out.println("List : "+personnes);
		System.out.println(personnes.contains(new Personne("ameena", 8)));
		
		

	}

}
