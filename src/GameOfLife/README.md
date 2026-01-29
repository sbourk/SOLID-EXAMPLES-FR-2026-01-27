Game of Life — Modélisation du domaine (Domain Driven Development)

**Contexte**

Cet exemple est utilisé après Rock Paper Scissors pour aller plus loin que la lisibilité du flux.

Ici, on ne s’intéresse plus seulement à comment lire le code, mais à comment nommer et structurer le domaine pour qu’il parle de lui-même.

**Objectif pédagogique**

L’objectif de cet exemple n’est pas de produire une implémentation optimale du Game of Life.

Il sert à démontrer :

* la modélisation orientée domaine (Domain-Driven Design)

* l’importance du langage du domaine dans le code

* comment déplacer la logique métier dans les objets plutôt que dans des conditions externes

**Principe clé**

Les règles du jeu sont exprimées à travers des méthodes qui utilisent le vocabulaire du domaine, par exemple :

    void iSurvived(Cell cell);
    void iDied(Cell cell);
    void iNowAmUndead(Cell cell);
    void iAmStillDead(Cell cell);


Ces méthodes ne décrivent pas comment la cellule change, mais ce qui lui arrive, du point de vue du domaine.

**Message clé**

Le code devient plus lisible et plus évolutif lorsque le langage du domaine est explicitement représenté dans le modèle.
