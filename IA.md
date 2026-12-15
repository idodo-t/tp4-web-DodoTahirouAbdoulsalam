Utilisation de l'IA dans le TP 4
Assistant utilisé : Claude (Anthropic). Les pages de correction du TP étaient inaccessibles (erreur 403 sur free.fr). Tout le code du TP a été écrit par l'IA d'après l'énoncé et ma classe LlmClient du TP 2. Il n'est pas copié de la correction. Voici les points les plus difficiles.

--- 1 ---
Utilisation : Classe TestTranformationQuestion (transformation de requête)
Problème rencontré : La question "Et dans le cours, avec quoi on le mesure ?" ramenait des extraits sur le routage.
Raison de l'utilisation de l'IA : Je devais comparer les résultats avec et sans transformation.
Prompt utilisé : (J'ai collé le log de mon terminal.)
Réponse de l'IA : Ajout de CompressingQueryTransformer, qui reformule la question avec l'historique.
Ce que j'ai appris : La recherche des extraits a besoin d'une question complète, sans "le" ambigu.

--- 2 ---
Utilisation : Classe TestAvecWeb (routage entre le PDF et le Web)
Problème rencontré : Des extraits du PDF étaient ajoutés à une question sur l'actualité.
Raison de l'utilisation de l'IA : Je devais expliquer ce comportement et le corriger (exercice bonus).
Prompt utilisé : (J'ai collé le log de mon terminal.)
Réponse de l'IA : Remplacement de DefaultQueryRouter par LanguageModelQueryRouter, avec une description de chaque source.
Ce que j'ai appris : DefaultQueryRouter interroge toutes les sources. LanguageModelQueryRouter les choisit avec le LM.

--- 3 ---
Utilisation : Application Web sur Payara
Problème rencontré : Erreur HTTP 500, java.lang.OutOfMemoryError: Java heap space.
Raison de l'utilisation de l'IA : L'application ne s'affichait pas.
Prompt utilisé : (J'ai envoyé une capture de la page d'erreur.)
Réponse de l'IA : Passer la mémoire de Payara de -Xmx512m à -Xmx2048m, redémarrer puis redéployer.
Ce que j'ai appris : La lecture des PDF et le calcul des embeddings demandent de la mémoire au serveur.
