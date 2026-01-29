package rockPaperScisorLizardSpock;

public class QuitterObject {

    private final String choice;

    public QuitterObject(String choice) {
        this.choice = choice;
    }

    public void Is(String quitString) {
            if(choice.equals(quitString)) {
                System.out.println("Live long and prosper.");
                throw new RuntimeException();
            }
    }
}
