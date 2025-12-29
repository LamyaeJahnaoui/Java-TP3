package com.set;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class TestSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Personne p1 = new Personne("Ali", 25);
        Personne p2 = new Personne("Sami", 30);
        Personne p3 = new Personne("Ali", 25); // même nom et âge que p1
        Personne p4 = new Personne("Nora", 20);
        Personne p5 = new Personne("Yassine", 30); // même âge que p2

        // 1️⃣ HashSet
        Set<Personne> hashSet = new HashSet<>();
        hashSet.add(p1);
        hashSet.add(p2);
        hashSet.add(p3);
        hashSet.add(p4);
        hashSet.add(p5);

        System.out.println("Contenu du HashSet :");
        for (Personne p : hashSet) {
            System.out.println(p);
        }

        // 2️⃣ TreeSet (ordre naturel : âge croissant)
        Set<Personne> treeSet = new TreeSet<>();
        treeSet.add(p1);
        treeSet.add(p2);
        treeSet.add(p3);
        treeSet.add(p4);
        treeSet.add(p5);
        System.out.println("\nContenu du TreeSet (tri par âge) :");
        for (Personne p : treeSet) {
            System.out.println(p);
        }
        Comparator<Personne> comparator = new Comparator<Personne>() {
            @Override
            public int compare(Personne p1, Personne p2) {
                // Tri décroissant selon le nom
                return p2.getNom().compareTo(p1.getNom());
            }
        };

        Set<Personne> tree = new TreeSet<>(comparator);
        tree.add(p1);
        tree.add(p2);
        tree.add(p3);
        tree.add(p4);
        tree.add(p5);

        System.out.println("La liste triée est : ");
        System.out.println(tree);

	}

}
