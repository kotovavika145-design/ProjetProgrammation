package up.mi.jgm.Partie1;

import java.util.Scanner;

public class Affectation {
	
	//Attributs
	private Groupe groupe;
	
	
	//Constructeur
	public Affectation(Groupe groupe) {
		this.groupe=groupe;
	}
	
	//Méthodes
	public void affectationNaive() {
		int n = groupe.getTaille();
		boolean[] prise = new boolean[n];
		Personne p;
		for(int i=0;i<n;i++) {
			p=groupe.getPersonne(i);
			for(int j=0;j<n;j++) {
				int c=p.getPreference(j);
				if(!prise[c-1]) {
					p.setChambre(c);
					prise[c-1]=true;
					break;
				}
			}
		}
	}
	
	public void echangerChambre(Scanner sc) {
		Personne a,b;
		String nom;
		System.out.println("Entrez le nom de la première personne");
		nom=sc.nextLine().trim();
		a=groupe.recherchePersonne(nom);
		System.out.println("Entrez le nom de la deuxième personne");
		nom=sc.nextLine().trim();
		b=groupe.recherchePersonne(nom);
		
		if(!ErreurSaisie.verifierPersonnes(a,b)) {
			return;
		}
		
		int tmp = a.getChambre();
		a.setChambre(b.getChambre());
		b.setChambre(tmp);
	}
	
	public void saisirPreferences(Scanner sc) {
		System.out.println("Entrez le nom suivi des préférences : ");
		String[] mots = sc.nextLine().trim().split("\\s+");
		Personne p = groupe.recherchePersonne(mots[0]);
		if (p==null){
			return;
		}
		int[] ordre = ErreurSaisie.verifierPreferences(mots, groupe.getTaille());
		if (ordre!=null){
			p.setPreferences(ordre);
		}
	}
}
