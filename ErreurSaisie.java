package up.mi.jgm.Partie1;
import java.util.Scanner;

// Classe utilitaire permettant de vérifier les saisies utilisateur.
public class ErreurSaisie {  
  // Constructeur
  private ErreurSaisie(){
  }

  // Lit un entier compris entre deux bornes incluses.
  // return entier valide saisi par l'utilisateur
  public static int lireEntier(Scanner sc, int min, int max){
        while (true){
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= min && n <= max){
                    return n;
                }
                System.out.println("Entrez un nombre entre " + min + " et " + max + ".");
            } catch (NumberFormatException e){
                System.out.println("Veuillez entrer un entier.");
            }
        }
    }

  // Vérifie que deux personnes existent et sont distinctes.
  // return true si les deux personnes sont valides
  public static boolean verifierPersonnes(Personne a, Personne b){
        if (a == null || b == null){
            return false;
        }
        if (a == b){
            System.out.println("Les deux personnes doivent être différentes.");
            return false;
        }
        return true;
    }

  // Vérifie et convertit les préférences saisies - le nombre, la validité et l'unicité des chambres
  // return tableau des préférences ou null si la saisie est incorrecte
  public static int[] verifierPreferences(String[] mots, int n){
    if (mots.length - 1 != n){
      System.out.println("Il faut donner exactement " + n + " chambres.");
      return null;
    }
    int[] ordre = new int[n];
    boolean[] vu = new boolean[n+1];
    for (int i=0; i<n; i++){
      int c;
      try{
        c = Integer.parseInt(mots[i+1]);
      } catch (NumberFormatException e){
        System.out.println("\"" +  mots[i+1] + "\" n'est pas un entier.");
        return null;
      }
      if (c<1 || c>n){
        System.out.println("La chambre " + c + " n'existe pas.");
        return null;
      }
      if (vu[c]){
        System.out.println("La chambre " + c + " est donnée deux fois.");
        return null;
      }
      vu[c] = true;
      ordre[i] = c;
    }
    return ordre;
  }
}
