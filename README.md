#🌱 Mini-Projet : Gestion évolutive d’une clientèle bancaire
[Exercice 1] Création et gestion d’une liste de clients
Contexte métier
Vous travaillez pour une banque qui souhaite moderniser son système de gestion de clientèle. La première étape consiste à modéliser les clients et permettre leur gestion en mémoire.
Énoncé
Créez une classe Client représentant un client de la banque (nom, prénom, ID unique, voire email).
Développez un composant ClientRepository chargé de stocker et de gérer les clients en mémoire à l’aide d’une collection adaptée (ex : ArrayList).
Vous devez fournir des méthodes pour ajouter, consulter et lister tous les clients.
Mettez en place la structure pour évolution future (interfaces...).
Respectez le SRP et commencez à intégrer TDD !
Critères de validation
• Les classes ont chacune une responsabilité claire (SRP) ;
• La gestion des clients est isolée (modularité) ;
• Les méthodes (addClient, findClientById, getAllClients) sont testées en TDD (JUnit) ;
• L’ajout d’un client avec un ID déjà présent doit lancer une exception structurée propre (ex : DuplicateClientIdException) ;
• La nouvelle exception doit être testée ;
• Documentation par Javadoc pour chaque classe publique et méthode.
Conseils/Principes
• SRP : Séparer entités et gestion de la collection ;
• Favoriser les interfaces pour permettre l’évolution (ex : futur stockage en base) ;
• Respecter la convention de nommage Java.
Exemples de tests à écrire
• Ajouter un nouveau client → OK ;
• Ajouter un client déjà existant (ID doublon) → exception ;
• Listing: la liste contient bien les clients ajoutés ;
• Recherche par ID : trouvé / non trouvé.
Definition of Done (DoD — Scrum)
• Couverture de tests ≥ 90% des méthodes critiques ;
• Pas de code mort ;
• Javadoc sur toutes les API publiques ;
• Tous les tests passent en CI locale.
[Exercice 2] Recherche avancée et filtrage dynamique
Contexte métier
Les chargés de clientèle souhaitent retrouver facilement des clients selon plusieurs critères (nom, prénom, email).
Énoncé
Enrichissez ClientRepository pour permettre des recherches dynamiques par attribut, en intégrant l’utilisation de streams (java.util.stream) et l’encapsulation des critères dans une interface de prédicat métier (ClientSpecification).
Critères de validation
• La nouvelle recherche respecte SRP (la gestion de la recherche peut être déléguée à une nouvelle classe/repository si besoin) ;
• Tests unitaires et d’intégration TDD pour les différentes recherches ;
• Utilisation correcte des streams et lambdas ;
• Tests sur les cas limites (aucun résultat, multiples résultats, critères invalides).
Conseils/Principes
• OCP (Open/Closed Principle) : Les nouveaux critères doivent être ajoutables sans modifier le code existant ;
• Utiliser l’injection de dépendances pour la stratégie de recherche si besoin ;
• Chaque classe garde une seule responsabilité.
Exemples de tests à écrire
• Filtrer par nom → liste correcte ;
• Filtrer par email (exact, partiel…) ;
• Usage d’un critère composite (nom ET prénom) ;
• Cas où rien n’est trouvé.
DoD
• Couverture de tests sur toutes les recherches ;
• Aucune duplication de logique ;
• Code extensible (ajout de nouveaux critères de recherche sans toucher l’existant).
[Exercice 3] Gestion des transactions clients et associations Map
Contexte métier
Chaque client peut avoir plusieurs transactions (dépôts, retraits). On souhaite pouvoir gérer efficacement — et de façon évolutive — les transactions associées à un client.
Énoncé
Enrichissez votre modèle en ajoutant la classe Transaction.
Utilisez une collection de type Map<ClientId, List<Transaction>> dans un nouveau composant (TransactionService).
Implémentez l’ajout, la consultation, la suppression de transactions pour un client.
Critères de validation
• Utilisation judicieuse et encapsulée d’une collection de type Map ;
• Les méthodes sont unitaires, responsables et extensibles (SRP/SOLID) ;
• Gestion robuste des erreurs (ex : client inconnu, suppression d’une transaction inexistante) avec exceptions dédiées testées ;
• TDD sur tous les workflows métier ;
• Logging minimal sur chaque opération critique (ex : ajout ou suppression de transaction) avec SLF4J ou équivalent.
Conseils/Principes
• LSP et ISP : les interfaces/abstractions sont respectées ;
• Découpage fort : les opérations sur transactions ne polluent pas la gestion des clients ;
• Favoriser des méthodes atomiques, facilement testables/mockables.
Exemples de tests à écrire
• Ajouter une transaction à un client connu/absent ;
• Lister toutes les transactions d’un client ;
• Supprimer une transaction qui existe/n’existe pas ;
• Gestion des erreurs métiers.
DoD
• Aucune fuite de dépendances entre modules ;
• Tests exhaustifs sur tous les cas critiques ;
• Logging présent.
[Exercice 4] Fonctionnalités avancées : statistiques et tri
Contexte métier
Le management souhaite pouvoir visualiser des statistiques (nombre de clients, montants moyens de transaction par client, top 5 clients par activité).
Énoncé
Ajoutez des méthodes dans un composant de type ReportingService :
• Calculer les montants moyens/maximum/minimum de transactions par client ;
• Lister les clients par nombre de transactions, filtrer le top N ;
• Afficher les transactions par date (triées/dédupliquées…).
Critères de validation
• Utilisation appropriée des API de collections avancées et Java Streams ;
• Méthodes atomiques, faciles à tester/unitaires/SRP ;
• TDD : chaque critère statistique amène un test spécifique ;
• Logging sur calculs longs ou critiques ;
• Robustesse : gestion des cas "vides" ou erreurs (aucun client, aucun mouvement).
Conseils/Principes
• DIP : injecter les dépendances nécessaires ;
• OCP : nouveaux critères/statistiques ajoutables sans casser l’existant ;
• S’assurer de la clarté des interfaces ;
• Prévoir l’évolutivité (ex : ajout futurs KPI/indicateurs via stratégie).
Exemples de tests à écrire
• Statistiques avec collection vide, un seul client, plusieurs clients ;
• Fonction "top 5" ;
• Cas de transactions négatives/invalides bien rejetés/tracés.
DoD
• Tests OK sur toutes agrégations/statistiques ;
• Documentation des méthodes statistiques ;
• Code ré-utilisable et plug & play pour d’autres besoins.
[Exercice 5] Extension & robustesse : Concurrence et persistance
Contexte métier
Le SI souhaite se préparer à de l’intégration asynchrone : la gestion clients/transactions doit pouvoir évoluer vers une implémentation concurrente thread-safe et (éventuellement) une migration en base de données.
Énoncé
• Refactorez les composants pour pouvoir changer facilement l’implémentation de la couche de stockage (in-memory vs thread-safe vs base relationnelle).
• Pour la version in-memory, implémentez une version concurrente (ConcurrentHashMap, CopyOnWriteArrayList...).
• Ajoutez des tests unitaires simulant des accès concurrents (JUnit + @RepeatedTest et ExecutorService).
• Dès maintenant, la couche de persistance doit être découplée (interfaces/factories).
Critères de validation
• Pas de fuite mémoire/barrière de pollution entre threads ;
• Interfaces utilisateurs cohérentes et inchangées en cas de changement technique ;
• Tous les modules testés, y compris en situations concurrentes (deadlock/race/test robustesse).
Conseils/Principes
• DIP : inversion complète des dépendances de stockage ;
• SRP : chaque couche reste simple dans sa responsabilité ;
• Design extensible pour une couche de DAO "pluggable" ;
• Préparation DI/IoC si besoin.
Exemples de tests à écrire
• Accès concurrent sur ajout/suppression client/transaction ;
• Implantation et test d’une "fake" DAO pour TDD ;
• Vérification de l’intégrité des données après accès concurrent.
DoD
• Couverture tests de non-régression ;
• Démonstration de l’évolutivité de la couche de persistance ;
• Tous les scénarios critiques concurrentiels couverts ;
• Documentation d’architecture pour la modularité/pluggabilité.
Rappels & Conseils Généraux
• Toujours séparer modèle, service business, et persistance ;
• Favoriser l’injection des dépendances pour la testabilité et extensibilité ;
• Utiliser des exceptions checked si c’est des erreurs métier contrôlables ;
• Utiliser logging et gestion d’erreurs robuste, ne jamais abandonner un bug silencieux ;
• TDD :
◦ Écrire toujours les tests avant la logique métier, s’assurer que les tests échouent pour la bonne raison au départ ;
◦ Refactoriser sans régression ;
• Respecter SRP/OCP/DIP/LSP/ISP pour toute nouvelle fonctionnalité.
Exemple d’évolutivité du mini-projet
Au fil des exercices, vous obtenez un code :
• Modulaire (on peut changer de persistance sans toucher métier ou API),
• Extensible (nouveaux critères/statistics/search facilement ajoutables),
• Solide grâce à la rigueur TDD et séparation des responsabilités,
• Testé (CI/CD, couverture, gestion des erreurs),
• Industriel (usage des patterns adaptés, de l’injection, du logging, etc.).
N'hésitez pas à demander un exemple d’implémentation pour un des exercices ou des exemples de tests JUnit concrets pour démarrer efficacement !

