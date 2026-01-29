## Supermarket — Inversion de dépendances et principes SOLID

**Contexte**

Cet exemple est utilisé pour introduire les principes **SOLID** à partir d’un cas concret et familier : le calcul d’un total dans un panier d’achat.

---

**Objectif pédagogique**

L’objectif de cet exemple n’est pas de modéliser un vrai système de caisse.

Il sert à démontrer quelques principes vue en classe.

* le **Dependency Inversion Principle**
* la séparation des responsabilités (**SRP**)
* l’application du **Open / Closed Principle**

---

**Principe clé**

* DI: le code dépend d’**abstractions**  //iCalc, iRebate, etc..
* O/C: les règles de rabais SONT injectées pour appliquer le Open / Close principle. 
* SRP: le system.out.println du cashier *pourrait* aller dans un autre classe sous une interface qui resemblerais à "CashierSays" ou "CashierOutput"

---

**Message clé**

> Un bon design permet de changer le comportement du système  
> sans avoir à modifier le code qui l’utilise.
