package rockPaperScisorLizardSpock;

import java.util.*;

public class RockPaperScissorLizardSpock {

    protected static final List<String> CHOICES =
            Arrays.asList("rock", "paper", "scissors", "lizard", "spock");

    private static final Map<String, Set<String>> WINS_AGAINST = new HashMap<>();

    static {
        WINS_AGAINST.put("rock", Set.of("scissors", "lizard"));
        WINS_AGAINST.put("paper", Set.of("rock", "spock"));
        WINS_AGAINST.put("scissors", Set.of("paper", "lizard"));
        WINS_AGAINST.put("lizard", Set.of("spock", "paper"));
        WINS_AGAINST.put("spock", Set.of("scissors", "rock"));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Rock Paper Scissors Lizard Spock");
        System.out.println("Type rock, paper, scissors, lizard, or spock");
        System.out.println("Type quit to exit");

        try {

            while (true) {
                System.out.print("\nYour choice: ");

                String playerChoice = scanner.nextLine().toLowerCase().trim();

                ////////////////////////////DEBUT DE L'EXEMPLE ///////////////////////////////////

                // Programmation intentionnelle / orientée flux :

                // Exemple de programmation intentionnelle (orientée flux).
                // Le comportement est exprimé comme une règle lisible,
                // ce qui améliore la compréhension et facilite l'évolution du code.

                // Observez comment la class Quitter deviens alors une classe de détection de mot clé.
                // On pourrait éventuellement  la rétuiliser  pour les autres options "rock,paper, etc.."
                // a condition de configurer sa sortie autrement qu'une exception, avec des callbacks par exemples.

                Quitter quit = new Quitter();
                quit.If(playerChoice).Is("quit");

                ////////////////////////// FIN DE L'EXEMPLE /////////////////////////////////////

                if (!CHOICES.contains(playerChoice)) {
                    System.out.println("Invalid choice. Try again.");
                    continue;
                }

                String computerChoice = CHOICES.get(random.nextInt(CHOICES.size()));

                System.out.println("Computer chose: " + computerChoice);

                if (playerChoice.equals(computerChoice)) {
                    System.out.println("Result: Draw");
                } else if (WINS_AGAINST.get(playerChoice).contains(computerChoice)) {
                    System.out.println("Result: You win!");
                } else {
                    System.out.println("Result: Computer wins!");
                }
            }
        } catch (Exception ex) {

        }

        scanner.close();
    }


}
