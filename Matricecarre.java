package arbitre;
import java.util.*;     // importe toutes les classes du package java.util (scanner "pour lire au clavier",
//Arraylist "pour les listes dynamiques", random " pour les nombres aleatoires", etc)

public class Matricecarre {  // declaration de la classe principale

			public static void main(String[] args) {  // point d'entrer du programme
				// TODO Auto-generate2d method stub
		        Scanner sc = new Scanner(System.in); // creation d'un objet scanner pour lire au clavier

		        int rows, cols; // declaration des variables pour lignes et colonnes
		        // On s'assure d'avoir une matrice carrée
		        
		        // boucle pou s'assurer que l'utilisateur entre matrice carrée (ligne = colonnes)
		        do { 
		            System.out.print("Entrez le nombre de lignes : "); // demande du nombre de ligne
		            rows = sc.nextInt(); // la lecture du nombre de ligne
		            System.out.print("Entrez le nombre de colonnes : ");  // demande du nombre de colonnes
		            cols = sc.nextInt(); //  la lecture du nombre de colonnes
		            if (rows != cols) { // verification de si la matrice n'est pas carrée
		                System.out.println("Erreur : la matrice doit être carrée. Réessayez.\n");
		                // message d'erreur
		            }
		        } while (rows != cols); // repeter tant que la matrice n'est pas carrée

		        int n = rows; // n represente la taille du matrice
		        int[][] mat = new int[n][n]; // declaration et creation de la matrice carrée

		        System.out.println("\nRemplissez la matrice");
		        // message d'information
		        
		        // double boucle pour parcourir chaque case de la matrice
		        for (int i = 0; i < n; i++) {
		        	// parcourir des lignes
		            for (int j = 0; j < n; j++)
		            { // parcourir des colonnes
		            	
		                // diagonale principale : i == j
		                // diagonale secondaire : i + j == n - 1
		            	
		                    System.out.print("Valeur pour l'élément [" + i + "][" + j + "] : ");
		                    mat[i][j] = sc.nextInt();
		                
		            }
		        }

		        // Affichage de la matrice finale
		        System.out.println("\nMatrice résultante :"); // message avant affichage 
		        for (int i = 0; i < n; i++) {
		        	// parcour des lignes pour l'affichage
		            for (int j = 0; j < n; j++) 
		            { // parcour des colonnes pour l'affichage
		                System.out.printf("%5d", mat[i][j]);
		            } // affichage formaté de chaque element
		            System.out.println();
		        }//retour a la ligne apres chaque ligne de la matrice
				

				for (int i=0;i<n;i++){ // boucle sur les lignes de la matrice
					for (int j=0;j<n;j++){ // boucle sur les colonnes de la matrice
						if(i!=j && i+j!=n-1){ // condition pour exclure la diagonale principale et la diagonale secondaire
							System.out.print(mat[i][j]+" "); // affiche l'element de la matrice sauf sur les diagonales
						}
					}
				}

		        sc.close(); // fermeture du scanner 
		    }
		

			

		}

	


