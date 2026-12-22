# Gestion D'un Pressing (TPO/JAVA)

## Context du projet
TP en Numerique 3 permettant de découvrir l'heritage et le polymorphisme en Java, en modelisant une application de gestion de de pressing : clients, catégories de vêtements (A, B, C), types de prestations et suivi des dépôts/retraits.

## Objectifs 
- Mettre en pratique la programmation orientée objet
- trier et rechercher des clients des depots, calculer les tarifs et fonction des prestations
- Sauvegarder et rechargé l'historique des clints et des depots a travers la lecture et l'ecriture de fichier .txt

## Fonctionnalités réalisées
- Classes `Client`, `Depot`, `Etablissement` et hiérarchie `Prestation` (`PrestationStandard`, `PrestationExpress`, `PrestationIntensive`).
- Tri lexicographique, recherche de clients et surcharges de methodes
- Traçabilité gâce aux FileWriter et FileReader 
- Menu Interactif 

## Technologies utilisées 
- Java, NetBeans, Git et GitHUB

## Comment ouvrir et exécuter le projet
### Application
- NetBeans IDE

### NetBeans
1. Ouvrir NetBeans et créer un nouveau projet Java (**File → New Project → Java with Ant → Java Application**).
2. Créer un package nommé "tppressing".
3. Placer les fichiers sources ".java" dans ce package (en conservant les noms de classes correspondant aux fichiers, par exemple « TPPressing.java", « Client.java", « Depot.java", etc.).
4. Lancer l'exécution sur la classe principale « TPPressing" 
