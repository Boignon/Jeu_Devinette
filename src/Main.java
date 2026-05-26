import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //creation de l'objet
        Scanner lecteur = new Scanner(System.in);
        // gestion automatique d'un nombre
        int nombreAleatoire = (int)(Math.random()*100)+1;
        System.out.println("devinez un Nombre : ");
        // controle de la valeur d'entrée
        for(int i=1; i<=10; i++){
            int nombreEntree = lecteur.nextInt();
            if(nombreEntree == nombreAleatoire){
                System.out.println("Bravo vous avez trouvez !");
                break;
            }else if(nombreEntree < nombreAleatoire){
                System.out.println("Nombre proposé plus petit !" );
            }else{
                System.out.println("Nombre proposé plus grand !");
            }
            if(i == 10){
                System.out.println("Dommage vous avez perdu car le nombre d'essai est atteint !");
            }
        }
    }
}