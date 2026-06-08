\# 🚀 Projet Hadoop : Optimisation des Petits Fichiers avec CombineFileInputFormat



\## Objectif

Résoudre le problème des "Small Files" dans Hadoop en regroupant plusieurs petits fichiers dans un seul split.



\## Problème Résolu

\- Trop de Map Tasks

\- Surcharge du NameNode

\- Mauvaises performances



\## Solution Implémentée

\- \*\*SmallFileInputFormat.java\*\* : Étend CombineFileInputFormat

\- \*\*SmallFileRecordReader.java\*\* : Lit les fichiers à l'intérieur du split combiné

\- \*\*WordCountWithCombine.java\*\* : Job MapReduce utilisant l'InputFormat personnalisé



\## Structure du Projet

\- input/ → Petits fichiers de test

\- src/main/java/com/hatime/ → Les 3 classes Java

\- exec\_combine.py → Script d'exécution

\- pom.xml → Configuration Maven



\## Schéma de Fonctionnement

(Pour le rapport : utilise les schémas Mermaid que je t'ai donnés au début)



\## Conclusion

Le projet permet de regrouper les petits fichiers avant traitement, améliorant significativement les performances Hadoop.

