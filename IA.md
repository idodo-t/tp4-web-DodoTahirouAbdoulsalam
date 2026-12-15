# Utilisation de l'IA - TP2 Web
## Utilisation  : corriger la NullPointerException au démarrage
- **Problème** : la page affichait HTTP 500 (NullPointerException).
- **Raison** : je ne comprenais pas la trace dans server.log.
- **Prompt** : j'ai collé les lignes du log (LlmClient.java:37, GoogleGenAiChatModel) avec la capture de l'erreur.
- **Réponse** : la clé de l'API était null car GEMINI_KEY n'était pas vue par Payara ; il fallait la définir puis redémarrer le serveur.
- **Ce que j'ai appris** : une variable d'environnement n'est lue qu'au démarrage du serveur, et dans une trace il faut chercher la première ligne de mon propre code.