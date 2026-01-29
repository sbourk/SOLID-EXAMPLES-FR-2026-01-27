package superMarket;

import java.util.ArrayList;

public class SuperMarket
{
    public static void main(String[] args) {
        // BUILDING THE APP

        User user = new User();

        /// ///// DEBUT EXAMPLE DI /////
        ArrayList<IRebate> rebateList = new ArrayList<>();
        RebateBundle bundleRebate = new RebateBundle();
        rebateList.add(bundleRebate);

        ICalculator calc = new Calculator(rebateList);
        ICashier cashier = new Cashier(calc); // Le cashier dépend ici de l'abstraction. Respect du Dependency Inversion Principle.
        /// ///// FIN EXAMPLE DI /////

        // NOTEZ QUE L'ON LIT LE CODE COMME SI C'EST UN LIVRE - ON N'A PAS BESOIN DE DÉCODER L'INTENTION EN ARRIÈRE DES FONCTIONS.
        // Ça peut être un exemple de Domain Driven Development — car on voit bien l'application du langage utilisé qui correspond au domaine.
        while(user.wantsToPurchaseGrocery())
        {
            String list;
            list = user.checkoutTheirGroceryList();
            cashier.scanGrocery(list);
        }
    }
}
