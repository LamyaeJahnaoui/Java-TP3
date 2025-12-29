package com.set;


import java.util.Objects;

public class Personne implements Comparable<Personne> {
	private String nom;
	private int age;
	public Personne(String n, int a) {
		nom=n;
		age=a;
	}
	@Override
	public boolean equals(Object obj) {
		
		if (this == obj) return true;

	   if(obj instanceof Personne p )
		   return age == p.age && nom.equals(p.nom);
	   return false;
	}
	@Override
	public int hashCode() {
	    return 31 * nom.hashCode() + age;
	}
	
	public int compareTo(Personne autre) {
		return this.age-autre.age;
	}
	@Override 
	public String toString() {
		return "Nom "+nom+"--Age "+age+" ans" ;
	}
	public String getNom() {
		
		return nom;
	}
	
	 //@Override
	   // public int compareTo(Personne autre) {
	     //   return Integer.compare(this.age, autre.age);
	
 }
	
	//@Override
	//public int hashCode() {
	   // return  Objects.hash(nom,age);
	//}


