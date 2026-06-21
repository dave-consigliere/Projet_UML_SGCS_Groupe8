====================================================
  SYSTEME DE GESTION - CLINIQUE SUUKA
  ISGE - Devoir de Groupe UML - 2024-2025
====================================================

COMPILATION
-----------
  javac -encoding UTF-8 cliniquesuuka/MainGUI.java cliniquesuuka/Main.java cliniquesuuka/model/*.java cliniquesuuka/gui/*.java

EXECUTION (interface graphique)
-------------------------------
  java cliniquesuuka.MainGUI

EXECUTION (version console)
----------------------------
  java cliniquesuuka.Main

COMPTES DE CONNEXION
--------------------
  admin      / admin123    (Administrateur)
  secretaire / sec123      (Secretaire medical)
  medecin    / med123      (Medecin)

PERSISTENCE DES DONNEES
-----------------------
Les donnees sont sauvegardees automatiquement dans
le fichier clinique_suuka.dat a chaque modification.
Au redemarrage, les donnees sont rechargees.
Pour repartir a zero, supprimez ce fichier.

PREREQUIS : Java JDK 8+, aucune bibliotheque externe.
