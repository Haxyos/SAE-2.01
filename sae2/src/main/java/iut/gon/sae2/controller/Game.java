package iut.gon.sae2.controller;

import iut.gon.sae2.entity.*;
import iut.gon.sae2.map.*;
import iut.gon.sae2.spell.Fight;
import iut.gon.sae2.spell.Spell;

import java.util.List;
import java.util.Scanner;

/**
 * La classe Game gère le déroulement du jeu dans un monde donné,
 * en contrôlant les déplacements du joueur, les combats contre les monstres,
 * ainsi que l'interaction avec les lieux.
 */
public class Game {

    /**
     * Le monde dans lequel se déroule le jeu.
     */
    private World world;

    /**
     * Le joueur contrôlé par l'utilisateur.
     */
    private Player player;

    /**
     * Le lieu courant où se trouve le joueur.
     */
    private Place currentPlace;

    /**
     * Initialise une nouvelle partie avec un monde et un joueur donnés.
     * Cherche automatiquement le lieu de départ dans le monde.
     *
     * @param world Le monde du jeu.
     * @param player Le joueur.
     */
    public Game(World world, Player player) {
        this.world = world;                  // Initialise la variable d'instance world
        this.player = player;                // Initialise la variable d'instance player
        this.currentPlace = findStartPlace(); // Cherche et définit le lieu de départ
    }

    /**
     * Cherche dans le monde le lieu marqué comme point de départ.
     *
     * @return Le lieu de départ ou null s'il n'en existe pas.
     */
    private Place findStartPlace() {
        // Parcours tous les lieux du monde
        for (Place p : world.cache.keySet()) {
            // Si le lieu est marqué comme start, on le retourne
            if (p.isStart()) {
                return p;
            }
        }
        // Aucun lieu de départ trouvé, retourne null
        return null;
    }

    /**
     * Démarre la boucle principale du jeu.
     * Permet au joueur de se déplacer entre les lieux,
     * de combattre les monstres, et de quitter la partie.
     */
    public void play() {
        Scanner scanner = new Scanner(System.in);  // Crée un scanner pour la saisie utilisateur
        System.out.println("Welcome in " + world.getName() + " !");  // Affiche un message de bienvenue

        // Boucle principale du jeu
        while (true) {
            // Vérifie que le lieu courant est défini
            if (currentPlace == null) {
                System.out.println("Error: No starting place defined."); // Erreur si aucun lieu de départ
                break;  // Sort de la boucle et termine le jeu
            }

            // Affiche le nom et la description du lieu actuel
            System.out.println("You are at " + currentPlace.getName() + ".");
            System.out.println(currentPlace.getDescription());

            // Affiche les options disponibles au joueur
            System.out.println("What do you want to do ?");
            System.out.println("\t0 - Move to another place");
            System.out.println("\t1 - Exit the game");

            int mainChoice = getIntInput(scanner, 0, 1);  // Lit la saisie utilisateur entre 0 et 1

            // Si le joueur veut quitter la partie
            if (mainChoice == 1) {
                System.out.println("Good bye!");  // Message d'au revoir
                break;  // Fin de la boucle et du jeu
            }

            // Si le joueur veut se déplacer
            if (mainChoice == 0) {
                List<Place> adj = currentPlace.getAdjacentsPlace(); // Liste des lieux adjacents au lieu actuel

                System.out.println("Where do you want to go ?");
                // Affiche les lieux adjacents avec un numéro pour choisir
                for (int i = 0; i < adj.size(); i++) {
                    System.out.println("\t" + i + " - " + adj.get(i).getName());
                }

                int placeChoice = getIntInput(scanner, 0, adj.size() - 1); // Saisie du lieu choisi

                currentPlace = adj.get(placeChoice);  // Mise à jour du lieu courant
                System.out.println("You are at " + currentPlace.getName() + ".");
                System.out.println(currentPlace.getDescription());

                Monster monster = currentPlace.getMonster();  // Récupère le monstre du lieu
                // Si un monstre est présent et vivant
                if (monster != null && monster.isAlive()) {
                    System.out.println("A fight begin !");  // Début du combat
                    combat(monster, scanner);                // Lance la méthode de combat
                    if (!player.isAlive()) {                  // Si le joueur est mort après combat
                        System.out.println("You lose...");
                        break;                                // Fin du jeu
                    }
                }

                // Si le lieu est un lieu de fin, le joueur gagne
                if (currentPlace.isEnd()) {
                    System.out.println("You win ! :D");
                    break;  // Fin de la partie
                }
            }
        }
        scanner.close();  // Ferme le scanner pour libérer la ressource
    }

    /**
     * Lit un entier au clavier compris entre min et max inclus.
     * Demande la saisie tant qu'une valeur correcte n'est pas fournie.
     *
     * @param scanner Le scanner pour lire l'entrée utilisateur.
     * @param min La valeur minimale acceptée.
     * @param max La valeur maximale acceptée.
     * @return La valeur entière saisie comprise entre min et max.
     */
    private int getIntInput(Scanner scanner, int min, int max) {
        while (true) {
            String line = scanner.nextLine();   // Lecture de la ligne saisie
            try {
                int value = Integer.parseInt(line.trim());  // Conversion en entier
                if (value >= min && value <= max) return value; // Vérification borne min/max
                else System.out.println("Please write a number between " + min + " & " + max); // Message erreur
            } catch (NumberFormatException e) {
                // En cas d'erreur de conversion, redemande la saisie
                System.out.println("Please write a number between " + min + " & " + max);
            }
        }
    }

    /**
     * Gère un combat entre le joueur et un monstre.
     * Le joueur peut choisir entre une attaque basique ou différents sorts.
     *
     * @param monster Le monstre à combattre.
     * @param scanner Scanner pour lire les choix du joueur.
     */
    private void combat(Monster monster, Scanner scanner) {
        Fight fight = new Fight(player);  // Création d'un objet Fight avec le joueur

        while (player.isAlive() && monster.isAlive()) {
            printCombatStatus(monster);  // Affiche l'état actuel du combat

            System.out.println("What do you want to do ?");
            System.out.println(" 0 - Basic attack");

            List<Spell> spells = player.getSpells();
            for (int i = 0; i < spells.size(); i++) {
                Spell spell = spells.get(i);
                System.out.println(" " + (i + 1) + " - " + spell.getName() + " (" + spell.getCost() + " mana)");
            }

            // Lecture du choix, de 0 à spells.size()
            int action = getIntInput(scanner, 0, spells.size());

            Spell spellToCast = null;

            if (action == 0) {
                spellToCast = null;  // Attaque basique (pas de sort)
            } else {
                spellToCast = spells.get(action - 1);  // Le sort choisi dans la liste
            }

            Entity winner = fight.turn(spellToCast); // Effectue un tour de combat avec le sort choisi

            if (winner != null) {
                if (winner instanceof Player) {
                    System.out.println("Player's win !");
                    currentPlace.setMonster(null);
                } else {
                    System.out.println("You lose...");
                }
                break;
            }

            winner = fight.newTurn();

            if (winner != null) {
                if (winner instanceof Player) {
                    System.out.println("Player's win !");
                    currentPlace.setMonster(null);
                } else {
                    System.out.println("You lose...");
                }
                break;
            }
        }
    }


    /**
     * Affiche l'état actuel du combat, incluant les points de vie,
     * armure, attaque, effets actifs et mana du joueur et du monstre.
     *
     * @param monster Le monstre en combat.
     */
    private void printCombatStatus(Monster monster) {
        System.out.println();  // Ligne vide pour espacer

        System.out.println("Player : ");
        // Affiche les PV actuels et max du joueur
        System.out.print("HP: [" + player.getCurrentHP() + "/" + player.getMaximumHP() + "], ");
        // Affiche l'armure du joueur
        System.out.print("ARM: " + player.getArmor() + ", ");
        // Affiche l'attaque du joueur
        System.out.print("ATT: " + player.getAttack() + ", ");
        // Affiche la liste des effets actifs sur le joueur
        System.out.print(effectsToString(player.getEffects()) + ", ");
        // Affiche le mana actuel du joueur
        System.out.println("MAN: " + player.getCurrentMana());

        System.out.println("Monster : ");
        // Affiche les PV du monstre
        System.out.print("HP: [" + monster.getCurrentHP() + "/" + monster.getMaximumHP() + "], ");
        // Affiche l'armure du monstre
        System.out.print("ARM: " + monster.getArmor() + ", ");
        // Affiche l'attaque du monstre
        System.out.print("ATT: " + monster.getAttack() + ", ");
        // Affiche les effets actifs sur le monstre
        System.out.println(effectsToString(monster.getEffects()));
        System.out.println(); // Ligne vide pour espacer
    }

    /**
     * Convertit une liste d'effets (sorts) en chaîne de caractères lisible.
     *
     * @param effects La liste des effets actifs.
     * @return Une chaîne représentant la liste des effets.
     */
    private String effectsToString(List<Spell> effects) {
        // Si pas d'effets, retourne une chaîne vide
        if (effects == null || effects.isEmpty()) return "";
        StringBuilder sb = new StringBuilder("["); // Début de la chaîne avec un crochet ouvrant
        for (int i = 0; i < effects.size(); i++) {
            sb.append(effects.get(i).toString());  // Ajoute la représentation textuelle de l'effet
            if (i < effects.size() - 1) sb.append(", "); // Sépare les effets par une virgule
        }
        sb.append("]"); // Ferme le crochet
        return sb.toString();  // Retourne la chaîne construite
    }
    
    public static void main(String[]args) {
    	Game game = new Game(new World(), new Player());
    	game.play();
    }
    
}
