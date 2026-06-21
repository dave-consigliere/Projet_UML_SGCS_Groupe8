====================================================
  SYSTEME DE GESTION - CLINIQUE SUUKA
  ISGE - Devoir de Groupe UML - 2025-2026
====================================================

COMPILATION
-----------
  javac -encoding UTF-8 cliniquesuuka/MainGUI.java cliniquesuuka/Main.java cliniquesuuka/model/*.java cliniquesuuka/gui/*.java

EXECUTION (interface graphique)
-------------------------------
  java cliniquesuuka.MainGUI ou double-cliquer simplement sur CliniqueSuuka.jar

EXECUTION (version console)
----------------------------
  java cliniquesuuka.Main

COMPTES DE CONNEXION
--------------------
  admin      / admin123    (Administrateur)
  secretaire / sec123      (Secrétaire médical)
  medecin    / med123      (Médecin)

PERSISTENCE DES DONNEES
-----------------------
Les données sont sauvegardées automatiquement dans
le fichier clinique_suuka.dat à chaque modification.
Au redémarrage, les données sont rechargées.
Pour repartir a zero, supprimez ce fichier.

PREREQUIS : Java JDK 8+, aucune bibliothèque externe.
