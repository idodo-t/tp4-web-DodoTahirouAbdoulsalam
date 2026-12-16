Utilisation de l'IA dans le TP 4 - Application Web  
Assistant utilisé : Claude (Anthropic). J'ai repris mon application du TP 2. La nouvelle classe LlmClient a été écrite par l'IA.  
  
Utilisation : Classe LlmClient, pom.xml et déploiement sur Payara  
Problème rencontré : Ajouter le RAG sur 2 PDF à mon chat, puis une erreur OutOfMemoryError sur Payara.  
Raison de l'utilisation de l'IA : Je voulais intégrer le routage et la transformation de requête, et l'application ne s'affichait pas.  
Prompt utilisé : "comment le faire dans le terminal ? [lancer sur Payara]", puis mes captures d'erreur.  
Réponse de l'IA : LlmClient avec LanguageModelQueryRouter et CompressingQueryTransformer, commandes asadmin, et -Xmx2048m au lieu de -Xmx512m.  
Ce que j'ai appris : La lecture des PDF et les embeddings demandent de la mémoire au serveur.  
