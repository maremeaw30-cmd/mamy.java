package arbitre;
//importation des classes necessaires
import java.util.Arrays;
import java.util.Scanner; // c'est une classe qui permet de lire des entrées de l'utlisateur

//
public class exercice2 {
         // methode principale du programme
	public static void main(String[] args) { //
		// TODO Auto-generated method stub
		// creation d'un outil scanner pour lire les entrées de l'utilisateur
	    Scanner scanner = new Scanner(System.in);

	    
	    // demande a l'utilisateur de saisir la taille du tableau
	    System.out.print("Entrez la taille du tableau : ");
	    int n = scanner.nextInt(); // lecture de la taille du tableau
	    int[] tableau = new int[n]; //creation d'un tableau d'entiers de taille n

	    // boucle pour lire les elements du tableau
	    for (int i = 0; i < n; i++) {
	    	// demande a l'utilisateur de saisir l'element i du tableau
	      System.out.print("Entrez l'élément " + (i + 1) + " : ");
	      tableau[i] = scanner.nextInt(); // lecture de l'element i du tableau
	    }

	    // demande a l'utilisateur de saisir la valeur k
	    System.out.print("Entrez la valeur k : ");
	    // lecture de la valeur k
	    int k = scanner.nextInt();
	    
        //trie du tableau
	    Arrays.sort(tableau);
	    //affichage du tableau trié
	    System.out.println("Tableau trié : " + Arrays.toString(tableau));
        // recherche de la valeur la plus proche de k
	    int valeurProche = trouverValeurProche(tableau, k);
	    //affichage de la valeur la plus proche de k
	    System.out.println("La valeur la plus proche de " + k + " est " + valeurProche);
        // affichage du maximum et du minimum du tableau
	    System.out.println("Max : " + tableau[tableau.length - 1]);
	    System.out.println("Min : " + tableau[0]);
        // demande a l'utilisateur de saisir la valeur a inserer
	    System.out.print("Entrez la valeur à insérer : ");
	    // lecture de la valeur a inserer
	    int v = scanner.nextInt();
	    
	    //insertion de la valeur dans le tableau
	    int[] nouveauTableau = insererValeur(tableau, v);
	    System.out.println("Nouveau tableau : " + Arrays.toString(nouveauTableau));
	  }// affichage du nouveau tableau

	// declaration de la valeur la plus proche de k
	  public static int trouverValeurProche(int[] tableau, int k) {
	    int valeurProche = tableau[0];// initialisation de la valeur la plus proche a la premiere valeur du tablau
	    // initialisation de la difference minimal a la difference entre k et la premiere valeur du tableau
	    int differenceMin = Math.abs(k - valeurProche);
// boucle pour parcourir le tableau a partir du deuxieme element
	    for (int i = 1; i < tableau.length; i++) {
	    	// calcul de la difference entre k et la valeur courante du tableau
	      int difference = Math.abs(k - tableau[i]);
// si la difference est inferieure a la  difference minimal , mis a jour de la valeur la plus proche  et de la difference minimal
	      if (difference < differenceMin) {
	        differenceMin = difference;
	        valeurProche = tableau[i];
	      }
	    }

	    return valeurProche; // retour de la valeur la plus proche de k
	  }
// declaration de la methode pour inserer une valeur dans le tableau
	  public static int[] insererValeur(int[] tableau, int v) {
		  // creation d'un nouveau tableau de taille superieure de 1 au tableau original
	    int[] nouveauTableau = new int[tableau.length + 1];
	    int i = 0; // initialisation de l'indice a 0
	    // boucle pour copier les elements du tableau original dans le nouveau tableau tant que les elements sont inferieures a v
	    while (i < tableau.length && tableau[i] < v) { 
	    	// copie de l'element i dans le tableau
	      nouveauTableau[i] = tableau[i];
	      i++; // incrementation de l'indice
	    }
	    // insertion de la valeur v dans le nouveau tableau a la postion i
	    nouveauTableau[i] = v;
	    // copie les elements restants du tableau original dans le nouveau tableau
	    System.arraycopy(tableau, i, nouveauTableau, i + 1, tableau.length - i);
	    // retour du nouveau tableau avec la valeur inserée
	    return nouveauTableau;
	  }
	}

 class exo2 {
    
}
